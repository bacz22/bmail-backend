package com.BulkMail_System_Be.bmail.model;

import jakarta.persistence.Id;
import lombok.*;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;
import org.springframework.data.redis.core.index.Indexed;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@RedisHash("token")
public class RedisToken {
    @Id
    private String id;

    @Indexed
    private String jwtId;

    @Indexed
    private String userId;

    private String email;

    private String tokenType;

    @TimeToLive
    private Long ttl;
}
