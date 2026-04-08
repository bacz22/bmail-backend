package com.BulkMail_System_Be.bmail.dto.request;

import lombok.*;

@Getter
public class LogoutRequest {
    private String accessToken;
    private String refreshToken;
}
