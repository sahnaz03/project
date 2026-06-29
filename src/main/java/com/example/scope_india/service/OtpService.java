package com.example.scope_india.service;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class OtpService {

    // This Map temporarily stores the OTPs in memory (Email -> OTP)
    private Map<String, String> otpStorage = new HashMap<>();

    // 1. Generate a 6-digit OTP and save it
    public String generateOtp(String email) {
        Random random = new Random();
        String otp = String.format("%06d", random.nextInt(1000000)); // Generates 000000 to 999999

        otpStorage.put(email, otp); // Save it in memory
        return otp;
    }

    // 2. Validate the OTP entered by the user
    public boolean validateOtp(String email, String enteredOtp) {
        String savedOtp = otpStorage.get(email);

        if (savedOtp != null && savedOtp.equals(enteredOtp)) {
            otpStorage.remove(email); // OTP is correct, remove it so it can't be reused
            return true;
        }
        return false;
    }
}
