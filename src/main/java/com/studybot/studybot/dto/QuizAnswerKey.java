package com.studybot.studybot.dto;

import jakarta.validation.constraints.NotBlank;

public record QuizAnswerKey(
        @NotBlank
        String questionNumber,
        @NotBlank
        String AnswerOption
) {
}
