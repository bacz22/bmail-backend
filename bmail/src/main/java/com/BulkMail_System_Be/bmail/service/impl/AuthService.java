package com.BulkMail_System_Be.bmail.service.impl;

import com.BulkMail_System_Be.bmail.dto.JwtInfo;
import com.BulkMail_System_Be.bmail.dto.TokenPayload;
import com.BulkMail_System_Be.bmail.dto.request.LoginRequest;
import com.BulkMail_System_Be.bmail.dto.request.LogoutRequest;
import com.BulkMail_System_Be.bmail.dto.request.RefreshTokenRequest;
import com.BulkMail_System_Be.bmail.dto.request.UserCreationRequest;
import com.BulkMail_System_Be.bmail.dto.response.LoginResponse;
import com.BulkMail_System_Be.bmail.dto.response.UserResponse;
import com.BulkMail_System_Be.bmail.exception.AppException;
import com.BulkMail_System_Be.bmail.exception.ErrorCode;
import com.BulkMail_System_Be.bmail.model.RedisToken;
import com.BulkMail_System_Be.bmail.model.User;
import com.BulkMail_System_Be.bmail.repository.RedisTokenRepository;
import com.BulkMail_System_Be.bmail.repository.UserRepository;
import com.BulkMail_System_Be.bmail.service.IAuthService;
import com.BulkMail_System_Be.bmail.service.IJwtService;
import com.BulkMail_System_Be.bmail.service.IMailService;
import com.nimbusds.jose.JOSEException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService implements IAuthService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final IJwtService iJwtService;
    private final RedisTokenRepository redisTokenRepository;

    private final IMailService iMailService;
    @Override
    public UserResponse register(UserCreationRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new AppException(ErrorCode.EMAIL_EXISTED);
        }

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        return UserResponse.toUserResponse(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        //login
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        User user = (User) authenticate.getPrincipal();

        //tao access token, refresh token
        TokenPayload accessPayload = iJwtService.generateAccessToken(user);
        TokenPayload refreshPayload = iJwtService.generateRefreshToken(user);

        Long ttl = (refreshPayload.getExpiredTime().getTime() - System.currentTimeMillis())/1000;

        //luu refresh token vao redis
        RedisToken refreshToken = RedisToken.builder()
                .id("refresh:" + refreshPayload.getJwtId())
                .jwtId(refreshPayload.getJwtId())
                .userId(user.getId())
                .email(user.getEmail())
                .tokenType("refresh")
                .ttl(ttl)
                .build();

        redisTokenRepository.save(refreshToken);
        //tra ve token
        return LoginResponse.builder()
                .accessToken(accessPayload.getToken())
                .refreshToken(refreshPayload.getToken())
                .build();
    }

    @Override
    public void logout(LogoutRequest request) throws ParseException {
        // 1. Parse access token
        JwtInfo jwtInfoAccess = iJwtService.parseToken(request.getAccessToken());
        Date expiredTimeAccess = jwtInfoAccess.getExpiredTime();

        // 2. Nếu access token chưa hết hạn → Thêm vào blacklist
        if (expiredTimeAccess.after(new Date())) {
            long ttl = (expiredTimeAccess.getTime() - System.currentTimeMillis()) / 1000;

            RedisToken blacklistToken = RedisToken.builder()
                    .id("blacklist:" + jwtInfoAccess.getJwtId())
                    .jwtId(jwtInfoAccess.getJwtId())
                    .userId(jwtInfoAccess.getUserId())
                    .email(jwtInfoAccess.getEmail())
                    .tokenType("blacklist")
                    .ttl(ttl)
                    .build();

            redisTokenRepository.save(blacklistToken);
        }

        // 3. Parse refresh token
        JwtInfo jwtInfoRefresh = iJwtService.parseToken(request.getRefreshToken());

        // 4. Xóa refresh token khỏi Redis
        String refreshTokenId = "refresh:" + jwtInfoRefresh.getJwtId();
        redisTokenRepository.deleteById(refreshTokenId);
    }

    @Override
    public LoginResponse refreshToken(RefreshTokenRequest request) throws ParseException, JOSEException {
        // 1. Parse refresh token
        JwtInfo jwtInfo = iJwtService.parseToken(request.getRefreshToken());

        // 2. Kiểm tra refresh token còn hạn không
        if (jwtInfo.getExpiredTime().before(new Date())) {
            throw new AppException(ErrorCode.REFRESH_TOKEN_EXPIRED);
        }

        // 3. Verify refresh token trong Redis
        if (!iJwtService.verifyToken(request.getRefreshToken(), "refresh")) {
            throw new AppException(ErrorCode.INVALID_TOKEN);
        }

        // 4. Lấy user từ database
        User user = userRepository.findByEmail(jwtInfo.getEmail())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOTFOUND));

        // 5. Generate access token mới
        TokenPayload newAccessPayload = iJwtService.generateAccessToken(user);

        // 6. Generate refresh token mới và rotate
        TokenPayload newRefreshPayload = iJwtService.generateRefreshToken(user);

        // Xóa refresh token cũ
        String oldRefreshId = "refresh:" + jwtInfo.getJwtId();
        redisTokenRepository.deleteById(oldRefreshId);

        // Lưu refresh token mới
        Long ttl = (newRefreshPayload.getExpiredTime().getTime() - System.currentTimeMillis()) / 1000;
        RedisToken newRefreshToken = RedisToken.builder()
                .id("refresh:" + newRefreshPayload.getJwtId())
                .jwtId(newRefreshPayload.getJwtId())
                .userId(user.getId())
                .email(user.getEmail())
                .tokenType("refresh")
                .ttl(ttl)
                .build();
        redisTokenRepository.save(newRefreshToken);

        // 7. Return tokens mới
        return LoginResponse.builder()
                .accessToken(newAccessPayload.getToken())
                .refreshToken(newRefreshPayload.getToken())
                .build();
    }

    @Override
    public void resetPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AppException(ErrorCode.EMAIL_NOTFOUND));

        String newRawPassword = UUID.randomUUID().toString().substring(0, 8);
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        user.setPassword(passwordEncoder.encode(newRawPassword));
        userRepository.save(user);
        iMailService.sendNewPasswordEmail(email, newRawPassword);
    }
}
