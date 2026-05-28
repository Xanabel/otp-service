package com.example.otp.service;

import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;

@Service
public class FileNotificationService {

    public void saveCode(String login, String code) {
        try (FileWriter writer = new FileWriter("otp-codes.txt", true)) {
            writer.write("User: " + login + ", OTP code: " + code + "\n");
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при сохранении OTP-кода в файл", e);
        }
    }
}