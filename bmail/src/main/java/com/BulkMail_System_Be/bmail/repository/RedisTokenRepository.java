package com.BulkMail_System_Be.bmail.repository;

import com.BulkMail_System_Be.bmail.model.RedisToken;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface RedisTokenRepository extends CrudRepository<RedisToken, String> {
    // Tìm theo jwtId
    Optional<RedisToken> findByJwtId(String jwtId);

    // logout all
    List<RedisToken> findByUserId(String userId);

    // Xóa tất cả token của user
    void deleteByUserId(String userId);
}
