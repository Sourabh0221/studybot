package com.studybot.studybot.service;

import com.studybot.studybot.dto.AiRequest;
import com.studybot.studybot.dto.AiResponse;
import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.template.st.StTemplateRenderer;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class TutorServiceImpl implements TutorService{

    private final ChatClient chatClient;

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


        String userMessage = question;

        String systemText = "you are a tutor for <tutor>";

        SystemPromptTemplate systemPromptTemplate = SystemPromptTemplate.builder()
                .renderer(StTemplateRenderer.builder().startDelimiterToken('<').endDelimiterToken('>').build())
                .template(systemText)
                .variables(Map.of("tutor","Java"))
                .build();

        PromptTemplate template = PromptTemplate.builder()
                .renderer(StTemplateRenderer.builder()
                        .startDelimiterToken('<')
                        .endDelimiterToken('>')
                        .build())
                .template(
                        """
                    Explain : <question>,
                    Student Level : <studentLevel>,
                    respond in : <language>,
                    Explain using example and code .
                
                """
                ).variables(
                        Map.of("question",question,
                                "studentLevel",studentLevel,
                                "language",language)
                )
                .build();

        Message systemMessage = systemPromptTemplate.createMessage();

        String prompt = template.render();

        Prompt prompt1 = Prompt.builder().messages(List.of(systemMessage)).build();

        String response = chatClient.prompt(prompt1)
                .user(prompt)
                .options(ChatOptions.builder()
                        .maxTokens(1000)
                        .model("qwen2.5:0.5b")
                        .temperature(0.7)
                        .topP(0.9))
                .call()
                .content();

        return new AiResponse(response);

    }
}
