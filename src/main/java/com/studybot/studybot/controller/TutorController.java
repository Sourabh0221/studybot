package com.studybot.studybot.controller;

import com.studybot.studybot.dto.*;
import com.studybot.studybot.service.TutorService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class TutorController {

    public final TutorService tutorService;


    @PostMapping("/communicate")
    public ResponseEntity<AiResponse> communicate(@RequestBody @Validated AiRequest request)
    {
        return ResponseEntity.ok(tutorService.askFromAi(request));
    }

    @PostMapping("/studyPlan")
    public ResponseEntity<StudyPlan> studyPlan(@RequestBody @Validated StudyPlanRequest studyPlanRequest)
    {
        return ResponseEntity.ok(tutorService.prepareStudyPlan(studyPlanRequest));
    }

    @PostMapping("/quiz")
    public ResponseEntity<QuizResponse> generateQuiz(@RequestBody @Validated QuizRequest quizRequest)
    {
        return ResponseEntity.ok(tutorService.generateQuiz(quizRequest));
    }

}
