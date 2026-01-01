package com.springproject.ai_system_design_interviewer.ai;

public class PromptBuilder {

    public static String buildEvaluationPrompt(String answer) {

        return """
        You are a FAANG system design interviewer.

        Evaluate the following system design answer.

        Score each dimension from 1 to 10:
        - scalability
        - availability
        - latency
        - dataModeling
        - tradeOffs

        Return ONLY valid JSON in this format:

        {
          "scalability": 0,
          "availability": 0,
          "latency": 0,
          "dataModeling": 0,
          "tradeOffs": 0,
          "feedback": "text"
        }

        Answer:
        """ + answer;
    }
}
