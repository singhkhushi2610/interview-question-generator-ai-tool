package com.khushi.interview_question_generator.service;

import com.khushi.interview_question_generator.dto.QuestionsList;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class InterviewQuestionService {

    private final ChatClient chatClient;

    public String generateQuestions(String topic, String difficulty) {
        String systemPrompt = """
            You are a senior technical interviewer.
            
            Your job is to generate 10 concise, professional, non-repetitive interview questions on topic: {topic} with difficulty level: {difficulty}
            
            Rules:
            - Questions must test conceptual understanding.
            - Avoid duplicates.
            - Do not include answers.
            - Tailor questions to the given topic and difficulty.
            - Keep language clear and industry-relevant.
            """;

        PromptTemplate promptTemplate = new PromptTemplate(systemPrompt);
        String renderedText = promptTemplate.render(Map.of("topic", topic, "difficulty", difficulty));

        var response =  chatClient.prompt()
                .user(renderedText)
                .call()
                .entity(QuestionsList.class);

        return response.questions();
    }
}
