package com.springproject.ai_system_design_interviewer.interview.question;

import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class QuestionEngine {

    private final Map<QuestionTopic, List<String>> baseQuestions =
            new EnumMap<>(QuestionTopic.class);

    public QuestionEngine() {

        baseQuestions.put(
                QuestionTopic.URL_SHORTENER,
                List.of(
                        "Design a URL Shortener like bit.ly",
                        "How would you handle collisions?",
                        "How do you ensure low latency at scale?"
                )
        );

        baseQuestions.put(
                QuestionTopic.FEED_SYSTEM,
                List.of(
                        "Design a social media feed system",
                        "Push vs pull model for feeds?",
                        "How would you rank posts?"
                )
        );

        baseQuestions.put(
                QuestionTopic.PAYMENT_GATEWAY,
                List.of(
                        "Design a payment gateway system",
                        "How do you ensure idempotency?",
                        "How do you handle failures?"
                )
        );

        baseQuestions.put(
                QuestionTopic.CHAT_SYSTEM,
                List.of(
                        "Design a real-time chat system",
                        "How would you handle message ordering?",
                        "How do you scale WebSockets?"
                )
        );
    }

    public String getInitialQuestion(QuestionTopic topic) {
        return baseQuestions.get(topic).get(0);
    }

    public String getFollowUpQuestion(
            QuestionTopic topic,
            QuestionDifficulty difficulty,
            int round
    ) {

        List<String> questions = baseQuestions.get(topic);

        int index = Math.min(round, questions.size() - 1);

        return questions.get(index);
    }
}
