package com.example.fundoonotes.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class OtpService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final long OTP_EXPIRATION = 5; // minutes

    public void saveOtp(String email, String otp) {
        redisTemplate.opsForValue()
                .set(email, otp, OTP_EXPIRATION, TimeUnit.MINUTES);
    }

    public String getOtp(String email) {
        return (String) redisTemplate.opsForValue().get(email);
    }

    public void deleteOtp(String email) {
        redisTemplate.delete(email);
    }
}