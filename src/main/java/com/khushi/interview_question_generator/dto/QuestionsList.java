package com.khushi.interview_question_generator.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

public record QuestionsList(
        String questions,
        String topic,
        String difficulty
    ) {
}
