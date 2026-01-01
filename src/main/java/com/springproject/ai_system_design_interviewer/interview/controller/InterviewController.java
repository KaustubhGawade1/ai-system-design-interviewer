package com.springproject.ai_system_design_interviewer.interview.controller;

import com.springproject.ai_system_design_interviewer.interview.question.QuestionEngine;
import com.springproject.ai_system_design_interviewer.interview.question.QuestionTopic;
import com.springproject.ai_system_design_interviewer.interview.session.InterviewSession;
import com.springproject.ai_system_design_interviewer.interview.session.InterviewSessionManager;
import org.springframework.web.bind.annotation.*;
import com.springproject.ai_system_design_interviewer.interview.evaluation.EvaluationEngine;
import com.springproject.ai_system_design_interviewer.interview.evaluation.EvaluationResult;
import com.springproject.ai_system_design_interviewer.interview.followup.FollowUpLogicEngine;
import com.springproject.ai_system_design_interviewer.interview.followup.WeaknessDetector;
import com.springproject.ai_system_design_interviewer.interview.evaluation.EvaluationCriteria;
import com.springproject.ai_system_design_interviewer.interview.followup.DifficultyAdjuster;

import java.util.Map;
@RestController

@RequestMapping("/interview")

public class InterviewController {

    private final InterviewSessionManager sessionManager;
    private final QuestionEngine questionEngine;
    private final EvaluationEngine evaluationEngine;   // 👈 HERE
    private final FollowUpLogicEngine followUpLogicEngine;
    private final WeaknessDetector weaknessDetector;
    private final DifficultyAdjuster difficultyAdjuster;

    public InterviewController(
            InterviewSessionManager sessionManager,
            QuestionEngine questionEngine,
            EvaluationEngine evaluationEngine,
            FollowUpLogicEngine followUpLogicEngine,
            WeaknessDetector weaknessDetector,
            DifficultyAdjuster difficultyAdjuster
    ) {
        this.sessionManager = sessionManager;
        this.questionEngine = questionEngine;
        this.evaluationEngine = evaluationEngine;
        this.followUpLogicEngine = followUpLogicEngine;
        this.weaknessDetector = weaknessDetector;
        this.difficultyAdjuster = difficultyAdjuster;
    }




    @PostMapping("/start")
    public Map<String, Object> startInterview() {

        InterviewSession session = sessionManager.startSession();

        QuestionTopic topic = QuestionTopic.URL_SHORTENER;

        String firstQuestion = questionEngine.getInitialQuestion(topic);
        session.addQuestion(firstQuestion);

        return Map.of(
                "sessionId", session.getSessionId(),
                "round", session.getRound(),
                "topic", topic,
                "question", firstQuestion
        );
    }

    @PostMapping("/answer")
    public Map<String, Object> submitAnswer(
            @RequestParam String sessionId,
            @RequestBody String answer
    ) {

        InterviewSession session = sessionManager.getSession(sessionId);
        sessionManager.submitAnswer(sessionId, answer);

        EvaluationResult evaluation = evaluationEngine.evaluate(answer);
        session.setDifficulty(
                difficultyAdjuster.adjust(evaluation.getOverallScore())
        );

        if (session.isCompleted()) {
            return Map.of(
                    "status", "COMPLETED",
                    "finalScore", evaluation.getOverallScore(),
                    "breakdown", evaluation.getScores(),
                    "feedback", evaluation.getFeedback()
            );
        }

        EvaluationCriteria weakArea =
                weaknessDetector.detectWeakestArea(evaluation);

        String followUpQuestion =
                followUpLogicEngine.getTargetedFollowUp(
                        QuestionTopic.URL_SHORTENER,
                        weakArea
                );

        session.addQuestion(followUpQuestion);

        return Map.of(
                "round", session.getRound(),
                "difficulty", session.getDifficulty(),
                "weakArea", weakArea,
                "question", followUpQuestion,
                "evaluation", evaluation.getScores(),
                "feedback", evaluation.getFeedback()
        );

    }

}

