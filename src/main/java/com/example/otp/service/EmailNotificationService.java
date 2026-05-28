package com.example.otp.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService {

    private final JavaMailSender mailSender;

    public EmailNotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendCode(String toEmail, String code) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();

            message.setTo(toEmail);
            message.setSubject("Ваш OTP-код");
            message.setText("Ваш код подтверждения: " + code);

            mailSender.send(message);

            System.out.println("Email отправлен на: " + toEmail);

        } catch (Exception e) {
            System.out.println("Email не отправлен, но приложение продолжает работать.");
            System.out.println("Причина: " + e.getMessage());
        }
    }
}
