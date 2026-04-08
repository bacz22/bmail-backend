package com.BulkMail_System_Be.bmail.service;

public interface IMailService {
    void sendNewPasswordEmail(String toEmail, String newPassword);
}
