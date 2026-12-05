package com.studybot.studybot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record QuizRequest(

        @NotBlank
        String topic,

        @NotNull
        QuizComplexity quizComplexity,

        @NotNull
        Integer numberOfQuestions,

        @NotNull
        Integer marksPerQuestion

) {
    public QuizRequest{
        if (marksPerQuestion==null)
        {
            marksPerQuestion = 1;
        }
    }
}
