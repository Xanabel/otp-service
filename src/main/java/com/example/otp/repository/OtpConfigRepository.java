package com.example.otp.repository;

import com.example.otp.model.OtpConfig;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OtpConfigRepository extends JpaRepository<OtpConfig, Long> {
}