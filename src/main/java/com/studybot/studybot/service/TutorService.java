package com.studybot.studybot.service;

import com.studybot.studybot.dto.AiRequest;
import com.studybot.studybot.dto.AiResponse;

public interface TutorService {

    public AiResponse askFromAi(AiRequest request);

}
