package com.BulkMail_System_Be.bmail.service.impl;

import com.BulkMail_System_Be.bmail.exception.AppException;
import com.BulkMail_System_Be.bmail.exception.ErrorCode;
import com.BulkMail_System_Be.bmail.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailServiceCustomizer implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new AppException(ErrorCode.EMAIL_NOTFOUND));
    }
}
