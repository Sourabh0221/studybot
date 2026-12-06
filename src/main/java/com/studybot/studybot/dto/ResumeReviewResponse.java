package com.studybot.studybot.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record ResumeReviewResponse(

        @NotNull
        int overallScore,

        @NotBlank
        String summary,

        List<String> strengths,

        List<String> weaknesses,

        List<String> missingSkills,

        List<String> improvements,

        List<SkillMatch> skillMatches,

        ExperienceReview experienceReview,

        List<String> recommendations

) {

    public record SkillMatch(
            String skill,
            String importance,
            boolean present,
            String remarks
    ) {}

    public record ExperienceReview(
            String requiredExperience,
            String candidateExperience,
            boolean experienceMatches,
            String remarks
    ) {}
}