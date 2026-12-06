package com.studybot.studybot.service;

import com.studybot.studybot.dto.*;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.template.st.StTemplateRenderer;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class TutorServiceImpl implements TutorService{

    private final ChatClient chatClient;
    private final ResumeParser resumeParser;

    @Value("classpath:/prompts/system-prompt.st")
    private Resource systemResource;

    @Value("classpath:/prompts/java-teacher.st")
    private Resource userResource;

    @Value("classpath:/prompts/study-plan.st")
    private Resource studyPlanResource;

    @Value("classpath:/prompts/quiz-plan.st")
    private Resource quizPlanResource;

    @Value("classpath:/prompts/user-resume.st")
    private Resource resumeUserResource;

    @Value("classpath:/prompts/resume-reviewer.st")
    private Resource resumeReviewerResource;


    @Override
    public AiResponse askFromAi(AiRequest request) {

        String question = request.question();
        String language = request.responseLanguage().name();
        String studentLevel = request.studentLevel().name();


//        String prompt = """
//                    Explain : %s,
//                    Student Level : %s,
//                    respond in : %s,
//                    Explain using example and code .
//                """.formatted(question,studentLevel,language);


//        String userMessage = question;
//
//        String systemText = "you are a tutor for <tutor>";

//        SystemPromptTemplate systemPromptTemplate = SystemPromptTemplate.builder()
//                .renderer(StTemplateRenderer.builder().startDelimiterToken('<').endDelimiterToken('>').build())
//                .resource(systemResource)
//                .variables(Map.of("tutor","Java"))
//                .build();

//        PromptTemplate template = PromptTemplate.builder()
//                .renderer(StTemplateRenderer.builder()
//                        .startDelimiterToken('<')
//                        .endDelimiterToken('>')
//                        .build())
//                .resource(userResource)
//                .variables(
//                        Map.of("question",question,
//                                "studentLevel",studentLevel,
//                                "language",language)
//                )
//                .build();
//
//        Message systemMessage = systemPromptTemplate.createMessage();
//
//        String prompt = template.render();
//
//        Prompt prompt1 = Prompt.builder().messages(List.of(systemMessage)).build();

        String response = chatClient.prompt()
                .templateRenderer(StTemplateRenderer.builder().startDelimiterToken('<').endDelimiterToken('>').build())
                .user(
                        promptUserSpec -> promptUserSpec.text(userResource).params(Map.of(
                                "question" , question,
                                "studentLevel", studentLevel,
                                "language", language
                        ))
                )
                .options(ChatOptions.builder()
                        .maxTokens(1000)
                        .model("qwen2.5:0.5b")
                        .temperature(0.7)
                        .topP(0.9))
                .call()
                .content();

        return new AiResponse(response);

    }

    @Override
    public StudyPlan prepareStudyPlan(StudyPlanRequest studyPlanRequest) {

        return chatClient.prompt()
                .templateRenderer(StTemplateRenderer.builder()
                        .startDelimiterToken('<')
                        .endDelimiterToken('>')
                        .build())
                .user(
                        promptUserSpec -> promptUserSpec
                                .text(studyPlanResource)
                                .param("topic",studyPlanRequest.topic())
                                .param("level",studyPlanRequest.level())
                                .param("days",studyPlanRequest.days())
                )
                .call()
                .entity(StudyPlan.class,v->v.useProviderStructuredOutput().validateSchema());

    }

    @Override
    public @Nullable QuizResponse generateQuiz(QuizRequest quizRequest) {

        return chatClient.prompt()
                .templateRenderer(StTemplateRenderer.builder()
                        .startDelimiterToken('<')
                        .endDelimiterToken('>')
                        .build())
                .user(
                        promptUserSpec -> promptUserSpec
                                .text(quizPlanResource)
                                .param("topic",quizRequest.topic())
                                .param("quizComplexity",quizRequest.quizComplexity())
                                .param("numberOfQuestions",quizRequest.numberOfQuestions())
                                .param("marksPerQuestion",quizRequest.marksPerQuestion())
                )
                .call()
                .entity(QuizResponse.class);
    }

    @Override
    public @Nullable ResumeReviewResponse reviewResume(MultipartFile resume, ResumeReviewRequest request) {

        String resumeText = resumeParser.extractText(resume);

        return chatClient.prompt()
                .templateRenderer(StTemplateRenderer.builder().startDelimiterToken('<').endDelimiterToken('>').build())
                .system(resumeReviewerResource)
                .options(ChatOptions.builder().maxTokens(10000))
                .user(promptUserSpec -> promptUserSpec
                        .text(resumeUserResource)
                        .param("jobDescription", request.jobDescription())
                        .param("resumeText", resumeText))
                .call()
                .entity(ResumeReviewResponse.class);

    }
}
