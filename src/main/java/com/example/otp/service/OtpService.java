package com.example.otp.service;

import com.example.otp.model.OtpCode;
import com.example.otp.model.OtpConfig;
import com.example.otp.model.User;
import com.example.otp.repository.OtpCodeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class OtpService {

    private final OtpCodeRepository otpCodeRepository;
    private final OtpConfigService otpConfigService;
    private final FileNotificationService fileNotificationService;
    private final EmailNotificationService emailNotificationService;
    private final TelegramNotificationService telegramNotificationService;

    public OtpService(OtpCodeRepository otpCodeRepository,
                      OtpConfigService otpConfigService,
                      FileNotificationService fileNotificationService,
                      EmailNotificationService emailNotificationService,
                      TelegramNotificationService telegramNotificationService) {
        this.otpCodeRepository = otpCodeRepository;
        this.otpConfigService = otpConfigService;
        this.fileNotificationService = fileNotificationService;
        this.emailNotificationService = emailNotificationService;
        this.telegramNotificationService = telegramNotificationService;
    }

    public OtpCode generateOtp(User user) {
        OtpConfig config = otpConfigService.getConfig();

        String code = generateRandomCode(config.getCodeLength());

        OtpCode otp = new OtpCode();
        otp.setUser(user);
        otp.setCode(code);
        otp.setStatus("ACTIVE");
        otp.setCreatedAt(LocalDateTime.now());
        otp.setExpiresAt(
                LocalDateTime.now().plusMinutes(
                        config.getValidityMinutes()
                )
        );

        OtpCode savedOtp = otpCodeRepository.save(otp);

        fileNotificationService.saveCode(user.getLogin(), code);

        emailNotificationService.sendCode(
                user.getLogin() + "@example.com",
                code
        );

        telegramNotificationService.sendCode(
                user.getLogin(),
                code
        );

        return savedOtp;
    }

    public boolean validateOtp(User user, String code) {
        OtpCode otp = otpCodeRepository.findByCodeAndStatus(code, "ACTIVE")
                .orElseThrow(() ->
                        new RuntimeException(
                                "Код не найден или уже использован"
                        )
                );

        if (!otp.getUser().getId().equals(user.getId())) {
            throw new RuntimeException(
                    "Код не принадлежит этому пользователю"
            );
        }

        if (otp.getExpiresAt().isBefore(LocalDateTime.now())) {
            otp.setStatus("EXPIRED");
            otpCodeRepository.save(otp);

            throw new RuntimeException("Код просрочен");
        }

        otp.setStatus("USED");
        otpCodeRepository.save(otp);

        return true;
    }

    private String generateRandomCode(int length) {
        Random random = new Random();
        StringBuilder code = new StringBuilder();

        for (int i = 0; i < length; i++) {
            code.append(random.nextInt(10));
        }

        return code.toString();
    }
}