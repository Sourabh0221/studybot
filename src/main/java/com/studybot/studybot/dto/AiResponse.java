package com.studybot.studybot.dto;

import jakarta.validation.constraints.NotBlank;


public record AiResponse(@NotBlank(
        message = "response cant be blank"
) String response) {
}
