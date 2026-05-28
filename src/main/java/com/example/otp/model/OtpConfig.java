package com.example.otp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "otp_config")
public class OtpConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int codeLength;

    private int validityMinutes;

    public OtpConfig() {
    }

    public OtpConfig(int codeLength, int validityMinutes) {
        this.codeLength = codeLength;
        this.validityMinutes = validityMinutes;
    }

    public Long getId() {
        return id;
    }

    public int getCodeLength() {
        return codeLength;
    }

    public int getValidityMinutes() {
        return validityMinutes;
    }

    public void setCodeLength(int codeLength) {
        this.codeLength = codeLength;
    }

    public void setValidityMinutes(int validityMinutes) {
        this.validityMinutes = validityMinutes;
    }
}