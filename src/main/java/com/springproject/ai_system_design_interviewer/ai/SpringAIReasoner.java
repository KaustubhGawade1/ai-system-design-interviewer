package com.springproject.ai_system_design_interviewer.ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
@Profile("ai")
@Service
public class SpringAIReasoner {


    private final ChatClient chatClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public SpringAIReasoner(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public StructuredAIResponse evaluate(String answer) {

        try {
            String prompt = PromptBuilder.buildEvaluationPrompt(answer);

            String aiResponse =
                    chatClient
                            .prompt()
                            .user(prompt)
                            .call()
                            .content();

            return objectMapper.readValue(aiResponse, StructuredAIResponse.class);

        } catch (Exception ex) {
            // FAIL SAFE: AI unavailable or malformed response
            return null;
        }
    }
}

