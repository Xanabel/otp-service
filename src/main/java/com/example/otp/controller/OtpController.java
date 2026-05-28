package com.example.otp.controller;

import com.example.otp.model.OtpCode;
import com.example.otp.model.User;
import com.example.otp.service.AuthService;
import com.example.otp.service.OtpService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/otp")
public class OtpController {

    private final OtpService otpService;
    private final AuthService authService;

    public OtpController(OtpService otpService,
                         AuthService authService) {
        this.otpService = otpService;
        this.authService = authService;
    }

    @GetMapping("/generate")
    public String generateOtp(@RequestParam String login) {
        User user = authService.findByLogin(login);

        OtpCode otp = otpService.generateOtp(user);

        return otp.getCode();
    }

    @GetMapping("/validate")
    public String validateOtp(@RequestParam String login,
                              @RequestParam String code) {
        User user = authService.findByLogin(login);

        otpService.validateOtp(user, code);

        return "Код подтверждён";
    }
}