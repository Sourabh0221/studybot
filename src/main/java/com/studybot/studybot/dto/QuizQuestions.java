package com.studybot.studybot.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record QuizQuestions(
        @NotBlank
        String question,
        @NotBlank
        List<String> options
) {
}
