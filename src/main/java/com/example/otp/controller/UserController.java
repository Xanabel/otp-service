package com.example.otp.controller;

import com.example.otp.service.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final JwtUtil jwtUtil;

    public UserController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/profile")
    public String profile(@RequestHeader(value = "Authorization", required = true) String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Отсутствует или некорректный токен Authorization");
        }

        String token = authHeader.replace("Bearer ", "").trim(); // убираем пробелы

        if (!jwtUtil.validateToken(token)) {
            throw new RuntimeException("Неверный токен");
        }

        String login = jwtUtil.getLoginFromToken(token);
        String role = jwtUtil.getRoleFromToken(token);

        return "Пользователь: " + login + ", роль: " + role;
    }
}
