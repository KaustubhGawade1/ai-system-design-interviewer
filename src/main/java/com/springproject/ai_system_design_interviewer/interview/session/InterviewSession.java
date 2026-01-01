package com.springproject.ai_system_design_interviewer.interview.session;
import com.springproject.ai_system_design_interviewer.interview.question.QuestionDifficulty;


import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.io.Serializable;

public class InterviewSession implements Serializable {

    private final String sessionId;
    private final Instant startedAt;
    private QuestionDifficulty difficulty = QuestionDifficulty.MEDIUM;

    private int round;
    private boolean completed;

    private final List<String> questionsAsked = new ArrayList<>();
    private final List<String> answersGiven = new ArrayList<>();

    public InterviewSession() {
        this.sessionId = UUID.randomUUID().toString();
        this.startedAt = Instant.now();
        this.round = 1;
        this.completed = false;
    }
    public QuestionDifficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(QuestionDifficulty difficulty) {
        this.difficulty = difficulty;
    }

    public String getSessionId() {
        return sessionId;
    }

    public int getRound() {
        return round;
    }

    public void incrementRound() {
        this.round++;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void complete() {
        this.completed = true;
    }

    public List<String> getQuestionsAsked() {
        return questionsAsked;
    }

    public List<String> getAnswersGiven() {
        return answersGiven;
    }

    public void addQuestion(String question) {
        this.questionsAsked.add(question);
    }

    public void addAnswer(String answer) {
        this.answersGiven.add(answer);
    }
}
