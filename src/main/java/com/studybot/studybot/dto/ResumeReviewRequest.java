package com.studybot.studybot.dto;

import jakarta.validation.constraints.NotBlank;

public record ResumeReviewRequest(
        @NotBlank(message = "job description should not be blank")
        String jobDescription
) {
}