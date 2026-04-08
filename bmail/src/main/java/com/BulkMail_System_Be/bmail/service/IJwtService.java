package com.BulkMail_System_Be.bmail.service;

import com.BulkMail_System_Be.bmail.dto.JwtInfo;
import com.BulkMail_System_Be.bmail.dto.TokenPayload;
import com.BulkMail_System_Be.bmail.model.User;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface IJwtService {
    TokenPayload generateAccessToken(User users);

    TokenPayload generateRefreshToken(User users);

    boolean verifyToken(String token, String tokenType) throws ParseException, JOSEException;

    JwtInfo parseToken(String token) throws ParseException;
}
