package com.springproject.ai_system_design_interviewer.interview.followup;

import com.springproject.ai_system_design_interviewer.interview.question.QuestionDifficulty;
import org.springframework.stereotype.Component;

@Component
public class DifficultyAdjuster {

    public QuestionDifficulty adjust(double averageScore) {

        if (averageScore < 5.0) {
            return QuestionDifficulty.EASY;
        }

        if (averageScore > 7.0) {
            return QuestionDifficulty.HARD;
        }

        return QuestionDifficulty.MEDIUM;
    }
}
