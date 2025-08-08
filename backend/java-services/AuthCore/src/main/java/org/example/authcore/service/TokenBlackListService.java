package org.example.authcore.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class TokenBlackListService {

    private final RedisTemplate<String, String> redisTemplate;
    private final static String PREFIX = "blacklist:";

    public TokenBlackListService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void blackListToken(String token, Duration duration) {
        redisTemplate.opsForValue().set(PREFIX + token, "true", duration);
    }

    public boolean isTokenBlackListed(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(PREFIX + token));
    }
}
