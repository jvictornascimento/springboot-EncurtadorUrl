package com.jvictornascimento.encurtador_url.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class SequenceService {

    private static final String SEQUENCE_KEY = "{shortener}:sequence";

    private final StringRedisTemplate redisTemplate;

    public SequenceService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Long nextId() {
        return redisTemplate.opsForValue().increment(SEQUENCE_KEY);
    }
}