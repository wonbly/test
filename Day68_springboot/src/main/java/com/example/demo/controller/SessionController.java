package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionController {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @GetMapping("/check-session/{sessionId}")
    public Object checkSession(@PathVariable String sessionId) {
        Object sessionData = redisTemplate.opsForValue().get(sessionId);
        if (sessionData == null) {
            return "Session not found in Redis!";
        }
        return sessionData;
    }
}
