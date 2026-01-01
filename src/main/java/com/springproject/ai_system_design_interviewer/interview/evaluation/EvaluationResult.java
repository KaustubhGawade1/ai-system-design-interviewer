package com.springproject.ai_system_design_interviewer.interview.evaluation;

import java.util.EnumMap;
import java.util.Map;

public class EvaluationResult {

    private final Map<EvaluationCriteria, Integer> scores =
            new EnumMap<>(EvaluationCriteria.class);

    private String feedback;
    private double overallScore;

    public void addScore(EvaluationCriteria criteria, int score) {
        scores.put(criteria, score);
    }

    public Map<EvaluationCriteria, Integer> getScores() {
        return scores;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public double getOverallScore() {
        return overallScore;
    }

    public void calculateOverallScore() {
        int total = scores.values().stream().mapToInt(Integer::intValue).sum();
        this.overallScore = total / (double) scores.size();
    }
}
