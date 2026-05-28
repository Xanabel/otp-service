package com.example.otp.controller;

import com.example.otp.model.OtpCode;
import com.example.otp.model.OtpConfig;
import com.example.otp.model.User;
import com.example.otp.repository.OtpCodeRepository;
import com.example.otp.service.AuthService;
import com.example.otp.service.OtpConfigService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final OtpConfigService otpConfigService;
    private final AuthService authService;
    private final OtpCodeRepository otpCodeRepository;

    public AdminController(OtpConfigService otpConfigService,
                           AuthService authService,
                           OtpCodeRepository otpCodeRepository) {
        this.otpConfigService = otpConfigService;
        this.authService = authService;
        this.otpCodeRepository = otpCodeRepository;
    }

    @GetMapping("/config")
    public OtpConfig getConfig() {
        return otpConfigService.getConfig();
    }

    @GetMapping("/config/update")
    public OtpConfig updateConfig(@RequestParam int codeLength,
                                  @RequestParam int validityMinutes) {
        return otpConfigService.updateConfig(codeLength, validityMinutes);
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return authService.getAllNonAdminUsers();
    }

    @GetMapping("/otp")
    public List<OtpCode> getAllOtpCodes() {
        return otpCodeRepository.findAll();
    }

    @GetMapping("/user/delete")
    public String deleteUser(@RequestParam Long id) {
        User user = authService.findById(id);

        List<OtpCode> userOtpCodes = otpCodeRepository.findAllByUserId(id);
        otpCodeRepository.deleteAll(userOtpCodes);

        authService.deleteUser(user);

        return "Пользователь и его OTP-коды удалены";
    }
}