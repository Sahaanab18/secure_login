package com.example.reset;

import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PasswordResetService {
    private final ConcurrentHashMap<String, OtpDetails> otpStorage = new ConcurrentHashMap<>();
    private final SecureRandom secureRandom = new SecureRandom();

    public String generateOTP(String userId) {
        String otp = String.format("%06d", secureRandom.nextInt(1000000));
        otpStorage.put(userId, new OtpDetails(otp, 5)); 
        return otp;
    }

    public boolean validateAndReset(String userId, String providedOtp, String newPassword) {
        OtpDetails stored = otpStorage.get(userId);
        if (stored == null || stored.isExpired() || !stored.getOtp().equals(providedOtp)) {
            return false;
        }
        otpStorage.remove(userId);
        return true;
    }
}