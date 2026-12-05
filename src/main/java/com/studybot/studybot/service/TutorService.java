package com.studybot.studybot.service;

import com.studybot.studybot.dto.*;
import org.jspecify.annotations.Nullable;

public interface TutorService {

    AiResponse askFromAi(AiRequest request);

    StudyPlan prepareStudyPlan(StudyPlanRequest studyPlanRequest);

    @Nullable QuizResponse generateQuiz(QuizRequest quizRequest);
}
