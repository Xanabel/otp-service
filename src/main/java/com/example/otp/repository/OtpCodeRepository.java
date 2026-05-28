package com.example.otp.repository;

import com.example.otp.model.OtpCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OtpCodeRepository extends JpaRepository<OtpCode, Long> {

    Optional<OtpCode> findByCodeAndStatus(String code, String status);

    List<OtpCode> findAllByUserId(Long userId);
}