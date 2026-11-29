package com.studybot.studybot.dto;

import jakarta.validation.constraints.NotBlank;


public record AiResponse(@NotBlank String response) {
}
