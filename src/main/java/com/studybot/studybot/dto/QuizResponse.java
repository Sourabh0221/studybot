package com.studybot.studybot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record QuizResponse(
        @NotBlank
        String title,

        @NotEmpty
        List<QuizQuestions> quizQuestionsList,

        @NotEmpty
        List<QuizAnswerKey> quizAnswerKey
) {
}
