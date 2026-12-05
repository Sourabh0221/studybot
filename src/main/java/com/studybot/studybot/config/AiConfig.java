package com.studybot.studybot.config;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
@RequiredArgsConstructor
public class AiConfig {

    @Value("classpath:/prompts/system-prompt.st")
    private Resource systemResource;

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
        return chatClientBuilder
                .defaultSystem(systemResource)
                .defaultOptions(
                ChatOptions.builder()
                        .maxTokens(1000)
                        .model("qwen2.5:0.5b")
                        .temperature(0.1)
                        .topP(0.9)
        ).build();
    }
}
