package com.BulkMail_System_Be.bmail.service.impl;

import com.BulkMail_System_Be.bmail.service.IMailService;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailService implements IMailService {

    private final JavaMailSender javaMailSender;

    @Override
    public void sendNewPasswordEmail(String toEmail, String newPassword) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("accclans1@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Yêu cầu cấp lại mật khẩu");
        message.setText("Chào bạn,\n\n" +
                "Mật khẩu của bạn đã được đặt lại.\n" +
                "Mật khẩu mới của bạn là: " + newPassword + "\n\n" +
                "Vui lòng đăng nhập và đổi lại mật khẩu để đảm bảo an toàn.\n" +
                "Trân trọng!");

        javaMailSender.send(message);
    }
}
