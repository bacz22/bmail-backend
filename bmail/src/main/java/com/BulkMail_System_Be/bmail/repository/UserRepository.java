package com.BulkMail_System_Be.bmail.repository;

import com.BulkMail_System_Be.bmail.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);

    boolean existsByEmailAndIdNot(String email, String id);
}
