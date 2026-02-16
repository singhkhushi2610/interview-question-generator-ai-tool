package com.khushi.interview_question_generator.controller;

import com.khushi.interview_question_generator.service.InterviewQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/interview-qs")
@RequiredArgsConstructor
public class InterviewQuestionController {

    private final InterviewQuestionService interviewQuestionService;

    @GetMapping()
    public String generateQuestions(@RequestParam String topic,
                                          @RequestParam String difficulty) {
        return interviewQuestionService.generateQuestions(topic, difficulty);
    }

}
