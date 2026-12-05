package com.studybot.studybot.service;

import com.studybot.studybot.controller.StudyPlanRequest;
import com.studybot.studybot.dto.AiRequest;
import com.studybot.studybot.dto.AiResponse;
import com.studybot.studybot.dto.StudyPlan;
import org.springframework.http.ResponseEntity;

public interface TutorService {

    AiResponse askFromAi(AiRequest request);

    StudyPlan prepareStudyPlan(StudyPlanRequest studyPlanRequest);
}
