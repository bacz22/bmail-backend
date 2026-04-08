package com.BulkMail_System_Be.bmail.controller;

import com.BulkMail_System_Be.bmail.dto.request.LoginRequest;
import com.BulkMail_System_Be.bmail.dto.request.LogoutRequest;
import com.BulkMail_System_Be.bmail.dto.request.RefreshTokenRequest;
import com.BulkMail_System_Be.bmail.dto.request.UserCreationRequest;
import com.BulkMail_System_Be.bmail.dto.response.ApiResponse;
import com.BulkMail_System_Be.bmail.dto.response.LoginResponse;
import com.BulkMail_System_Be.bmail.dto.response.UserResponse;
import com.BulkMail_System_Be.bmail.service.IAuthService;
import com.nimbusds.jose.JOSEException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/auth")
public class AuthController {

    private final IAuthService iAuthService;

    @PostMapping("/register")
    public ApiResponse<UserResponse> register(@RequestBody @Valid UserCreationRequest request){
        return ApiResponse.<UserResponse>builder()
                .errorCode(0)
                .errorMessage("")
                .data(iAuthService.register(request))
                .build();
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody @Valid LoginRequest request){
        return ApiResponse.<LoginResponse>builder()
                .errorCode(0)
                .errorMessage("")
                .data(iAuthService.login(request))
                .build();
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(@RequestBody LogoutRequest request) throws ParseException {
        iAuthService.logout(request);
        return ApiResponse.<Void>builder()
                .errorCode(0)
                .errorMessage("")
                .build();
    }

    @PostMapping("/refresh")
    public ApiResponse<LoginResponse> refresh(@RequestBody RefreshTokenRequest request) throws ParseException, JOSEException {
        return ApiResponse.<LoginResponse>builder()
                .errorCode(0)
                .errorMessage("")
                .data(iAuthService.refreshToken(request))
                .build();
    }

    @PostMapping("/forgot-password")
    public ApiResponse<Void> forgotPassword(@RequestParam String email){
        iAuthService.resetPassword(email);
        return ApiResponse.<Void>builder()
                .errorCode(0)
                .errorMessage("")
                .build();
    }
}
