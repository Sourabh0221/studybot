package com.studybot.studybot.service;

import com.studybot.studybot.dto.AiRequest;
import com.studybot.studybot.dto.AiResponse;
import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TutorServiceImpl implements TutorService{

    private final ChatClient chatClient;

    @Override
    public AiResponse askFromAi(AiRequest request) {

        String response = chatClient.prompt()
                .user(request.question())
                .call()
                .content();

        return new AiResponse(response);

    }
}
