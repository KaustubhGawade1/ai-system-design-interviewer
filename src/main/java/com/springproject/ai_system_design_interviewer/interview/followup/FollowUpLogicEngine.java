package com.springproject.ai_system_design_interviewer.interview.followup;

import com.springproject.ai_system_design_interviewer.interview.evaluation.EvaluationCriteria;
import com.springproject.ai_system_design_interviewer.interview.question.QuestionTopic;
import org.springframework.stereotype.Service;

@Service
public class FollowUpLogicEngine {

    public String getTargetedFollowUp(
            QuestionTopic topic,
            EvaluationCriteria weakArea
    ) {

        return switch (weakArea) {

            case SCALABILITY ->
                    "How would your design behave with 100x traffic growth?";

            case AVAILABILITY ->
                    "What happens during a regional failure?";

            case LATENCY ->
                    "Where are your latency bottlenecks and how do you optimize them?";

            case DATA_MODELING ->
                    "How is your data modeled and partitioned at scale?";

            case TRADE_OFFS ->
                    "What trade-offs did you consider and why did you choose this design?";

            default ->
                    "Can you walk through your design in more detail?";
        };
    }
}

