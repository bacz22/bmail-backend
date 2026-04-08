package com.BulkMail_System_Be.bmail.service;

import com.BulkMail_System_Be.bmail.dto.request.LoginRequest;
import com.BulkMail_System_Be.bmail.dto.request.LogoutRequest;
import com.BulkMail_System_Be.bmail.dto.request.RefreshTokenRequest;
import com.BulkMail_System_Be.bmail.dto.request.UserCreationRequest;
import com.BulkMail_System_Be.bmail.dto.response.LoginResponse;
import com.BulkMail_System_Be.bmail.dto.response.UserResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface IAuthService {
    UserResponse register(UserCreationRequest request);

    LoginResponse login(LoginRequest request);

    void logout(LogoutRequest request) throws ParseException;

    LoginResponse refreshToken(RefreshTokenRequest request) throws ParseException, JOSEException;

    void resetPassword(String email);
}
