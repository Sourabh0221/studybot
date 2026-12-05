package com.studybot.studybot.dto;

import jakarta.validation.constraints.NotBlank;

public record AiRequest(
        @NotBlank( message = "question cant be blank")
        String question,
        StudentLevel studentLevel,
        ResponseLanguage responseLanguage) {

    public AiRequest{
        if(responseLanguage == null)
        {
            responseLanguage = ResponseLanguage.ENGLISH;
        }
        if(studentLevel == null)
        {
            studentLevel = StudentLevel.BEGINNER;
        }
    }
}
