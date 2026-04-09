package com.example.fundoonotes.service.impl;

import com.example.fundoonotes.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisServiceImpl implements RedisService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public void saveOtp(String email, String otp) {
        redisTemplate.opsForValue().set(email, otp, 5, TimeUnit.MINUTES);
    }

    @Override
    public String getOtp(String email) {
        return redisTemplate.opsForValue().get(email);
    }
    public void blacklistToken(String token) {
        redisTemplate.opsForValue().set(token, "blacklisted");
    }

    public boolean isBlacklisted(String token) {
        return redisTemplate.hasKey(token);
    }


}