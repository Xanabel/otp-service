package com.example.otp.service;

import org.springframework.stereotype.Service;

@Service
public class TelegramNotificationService {

    public void sendCode(String destination, String code) {
        System.out.println(
                "Telegram OTP для " + destination + ": " + code
        );
    }
}