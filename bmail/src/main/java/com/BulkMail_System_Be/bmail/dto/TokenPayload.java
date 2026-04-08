package com.BulkMail_System_Be.bmail.dto;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TokenPayload {
    private String token;
    private String jwtId;
    private Date expiredTime;
}
