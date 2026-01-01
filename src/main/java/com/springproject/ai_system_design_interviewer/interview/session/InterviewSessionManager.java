package com.springproject.ai_system_design_interviewer.interview.session;

import com.springproject.ai_system_design_interviewer.interview.memory.RedisInterviewRepository;
import org.springframework.stereotype.Service;

@Service
public class InterviewSessionManager {

    private final RedisInterviewRepository repository;

    public InterviewSessionManager(RedisInterviewRepository repository) {
        this.repository = repository;
    }

    public InterviewSession startSession() {
        InterviewSession session = new InterviewSession();
        repository.save(session);
        return session;
    }

    public InterviewSession getSession(String sessionId) {
        InterviewSession session = repository.findById(sessionId);
        if (session == null) {
            throw new IllegalArgumentException("Session not found");
        }
        return session;
    }

    public void submitAnswer(String sessionId, String answer) {
        InterviewSession session = getSession(sessionId);

        session.addAnswer(answer);
        session.incrementRound();

        if (session.getRound() > 5) {
            session.complete();
        }

        repository.save(session);
    }
}
