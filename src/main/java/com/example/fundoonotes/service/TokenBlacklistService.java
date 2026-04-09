package com.example.fundoonotes.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class TokenBlacklistService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    public void blacklistToken(String token) {
        redisTemplate.opsForValue().set(token, "blacklisted");
    }

    public boolean isBlacklisted(String token) {
        return redisTemplate.hasKey(token);
    }


}