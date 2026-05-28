package com.example.otp.controller;

import com.example.otp.model.User;
import com.example.otp.service.AuthService;
import com.example.otp.service.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthService authService, JwtUtil jwtUtil) {
        this.authService = authService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public User register(@RequestParam String login,
                         @RequestParam String password) {
        return authService.register(login, password, "USER");
    }

    @GetMapping("/login")
    public String login(@RequestParam String login,
                        @RequestParam String password) {
        User user = authService.login(login, password);
        return jwtUtil.generateToken(user.getLogin(), user.getRole());
    }
}