package com.studybot.studybot.service;

import org.apache.tika.Tika;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@Component
public class ResumeParser {

    private final Tika tika = new Tika();

    public String extractText(MultipartFile file)
    {

        if(file==null || file.isEmpty())
        {
            throw new IllegalArgumentException("Resume file is empty");
        }


        try (InputStream inputStream = file.getInputStream()){

            return tika.parseToString(inputStream);
        }
        catch (Exception e)
        {
            throw new IllegalArgumentException("unable parse",e);
        }


    }
}
