package com.springproject.ai_system_design_interviewer.interview.followup;

import com.springproject.ai_system_design_interviewer.interview.evaluation.EvaluationCriteria;
import com.springproject.ai_system_design_interviewer.interview.evaluation.EvaluationResult;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class WeaknessDetector {

    public EvaluationCriteria detectWeakestArea(EvaluationResult result) {

        return result.getScores()
                .entrySet()
                .stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(EvaluationCriteria.SCALABILITY);
    }
}
