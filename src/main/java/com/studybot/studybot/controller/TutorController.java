package com.studybot.studybot.controller;

import com.studybot.studybot.dto.*;
import com.studybot.studybot.service.TutorService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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

    @PostMapping("/resumeReview")
    public ResponseEntity<ResumeReviewResponse> reviewResume(
            @RequestPart("resume") MultipartFile resume,
            @RequestPart("request") ResumeReviewRequest request
    )
    {
        return ResponseEntity.ok(tutorService.reviewResume(resume, request));
    }

}
