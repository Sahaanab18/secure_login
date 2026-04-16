package com.example.reset;

import java.time.LocalDateTime;

public class OtpDetails {
    private final String otp;
    private final LocalDateTime expiryTime;

    public OtpDetails(String otp, int expiryMinutes) {
        this.otp = otp;
        this.expiryTime = LocalDateTime.now().plusMinutes(expiryMinutes);
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiryTime);
    }

    public String getOtp() { return otp; }
}