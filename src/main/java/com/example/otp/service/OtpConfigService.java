package com.example.otp.service;

import com.example.otp.model.OtpConfig;
import com.example.otp.repository.OtpConfigRepository;
import org.springframework.stereotype.Service;

@Service
public class OtpConfigService {

    private final OtpConfigRepository otpConfigRepository;

    public OtpConfigService(OtpConfigRepository otpConfigRepository) {
        this.otpConfigRepository = otpConfigRepository;
    }

    public OtpConfig getConfig() {
        return otpConfigRepository.findAll()
                .stream()
                .findFirst()
                .orElseGet(() ->
                        otpConfigRepository.save(
                                new OtpConfig(6, 5)
                        )
                );
    }

    public OtpConfig updateConfig(int codeLength, int validityMinutes) {
        OtpConfig config = getConfig();

        config.setCodeLength(codeLength);
        config.setValidityMinutes(validityMinutes);

        return otpConfigRepository.save(config);
    }
}