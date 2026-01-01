package com.springproject.ai_system_design_interviewer.interview.memory;

import com.springproject.ai_system_design_interviewer.interview.session.InterviewSession;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

@Repository
public class RedisInterviewRepository {

    private static final String PREFIX = "interview:";

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisInterviewRepository(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void save(InterviewSession session) {
        redisTemplate.opsForValue()
                .set(PREFIX + session.getSessionId(), session, Duration.ofHours(1));
    }

    public InterviewSession findById(String sessionId) {
        return (InterviewSession) redisTemplate.opsForValue()
                .get(PREFIX + sessionId);
    }

    public void delete(String sessionId) {
        redisTemplate.delete(PREFIX + sessionId);
    }
}

