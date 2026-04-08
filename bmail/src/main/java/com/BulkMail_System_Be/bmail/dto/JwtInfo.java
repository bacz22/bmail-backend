package com.BulkMail_System_Be.bmail.dto;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JwtInfo {
    private String jwtId;
    private Date issueTime;
    private Date expiredTime;
    private String email;
    private String userId;
    private String type;
}
