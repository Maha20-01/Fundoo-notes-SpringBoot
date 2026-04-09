package com.example.fundoonotes.service;

public interface RedisService {

    void saveOtp(String email, String otp);

    String getOtp(String email);

    // ✅ ADD THESE
    void blacklistToken(String token);

    boolean isBlacklisted(String token);
}