package com.springproject.ai_system_design_interviewer.interview.evaluation;

import org.springframework.stereotype.Service;
import com.springproject.ai_system_design_interviewer.ai.SpringAIReasoner;
import com.springproject.ai_system_design_interviewer.ai.StructuredAIResponse;

    @Service
    public class EvaluationEngine {

        /**
         * Deterministic rule-based evaluation.
         * AI will enhance this later, not replace it.
         */
        public EvaluationResult evaluate(String answer) {

            EvaluationResult result = new EvaluationResult();

            // Very simple keyword-based heuristics (phase 1)
            scoreScalability(answer, result);
            scoreAvailability(answer, result);
            scoreLatency(answer, result);
            scoreDataModeling(answer, result);
            scoreTradeOffs(answer, result);

            result.calculateOverallScore();
            result.setFeedback(generateFeedback(result));

            return result;
        }

        private void scoreScalability(String answer, EvaluationResult result) {
            int score = answer.contains("scale") || answer.contains("shard") ? 7 : 4;
            result.addScore(EvaluationCriteria.SCALABILITY, score);
        }

        private void scoreAvailability(String answer, EvaluationResult result) {
            int score = answer.contains("replica") || answer.contains("failover") ? 7 : 4;
            result.addScore(EvaluationCriteria.AVAILABILITY, score);
        }

        private void scoreLatency(String answer, EvaluationResult result) {
            int score = answer.contains("cache") || answer.contains("latency") ? 7 : 4;
            result.addScore(EvaluationCriteria.LATENCY, score);
        }

        private void scoreDataModeling(String answer, EvaluationResult result) {
            int score = answer.contains("schema") || answer.contains("database") ? 7 : 4;
            result.addScore(EvaluationCriteria.DATA_MODELING, score);
        }

        private void scoreTradeOffs(String answer, EvaluationResult result) {
            int score = answer.contains("trade-off") || answer.contains("pros and cons") ? 7 : 4;
            result.addScore(EvaluationCriteria.TRADE_OFFS, score);
        }

        private String generateFeedback(EvaluationResult result) {

            if (result.getOverallScore() < 5) {
                return "Answer lacks depth. Consider discussing scalability, caching, and failure handling.";
            }

            if (result.getOverallScore() < 7) {
                return "Decent design. Improve trade-off analysis and failure scenarios.";
            }

            return "Strong system design answer. Well-balanced across core dimensions.";
        }
    }

