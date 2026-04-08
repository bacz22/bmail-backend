package com.BulkMail_System_Be.bmail.configuration;

import com.BulkMail_System_Be.bmail.model.User;
import com.BulkMail_System_Be.bmail.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class ApplicationInitConfiguration {

    private final PasswordEncoder passwordEncoder;

    @Bean
    ApplicationRunner applicationRunner(UserRepository userRepository){
        return args -> {
            if (userRepository.findByEmail("admin@gmail.com").isEmpty()){
                User user = User.builder()
                        .email("admin@gmail.com")
                        .password(passwordEncoder.encode("admin123"))
                        .fullName("admin")
                        .role("ADMIN")
                        .isVerified(true)
                        .build();
                userRepository.save(user);
            }
        };
    }
}
