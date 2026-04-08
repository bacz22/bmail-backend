package com.BulkMail_System_Be.bmail.service.impl;

import com.BulkMail_System_Be.bmail.dto.request.UserChangePasswordRequest;
import com.BulkMail_System_Be.bmail.dto.request.UserUpdateRequest;
import com.BulkMail_System_Be.bmail.dto.response.UserResponse;
import com.BulkMail_System_Be.bmail.exception.AppException;
import com.BulkMail_System_Be.bmail.exception.ErrorCode;
import com.BulkMail_System_Be.bmail.model.User;
import com.BulkMail_System_Be.bmail.repository.UserRepository;
import com.BulkMail_System_Be.bmail.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse getInfo() {
        String userId = getCurrentUserId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOTFOUND));
        return UserResponse.toUserResponse(user);
    }

    @Override
    public UserResponse updateProfile(UserUpdateRequest request) {
        String userId = getCurrentUserId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOTFOUND));
        if(userRepository.existsByEmailAndIdNot(request.getEmail(), userId)){
            throw new AppException(ErrorCode.EMAIL_EXISTED);
        }
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        userRepository.save(user);
        return UserResponse.toUserResponse(user);
    }

    @Override
    public void changePassword(UserChangePasswordRequest request) {
        String userId = getCurrentUserId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOTFOUND));

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String userPassword = user.getPassword();
        if(!passwordEncoder.matches(request.getOldPassword(), userPassword)){
            throw new AppException(ErrorCode.PASSWORD_NOT_MATCHES);
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    private String getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Jwt jwt = (Jwt) auth.getPrincipal();
        return jwt.getClaim("userId");
    }
}
