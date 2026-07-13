package com.nilesh.whatbeatwhat.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nilesh.whatbeatwhat.config.GroqConfig;
import com.nilesh.whatbeatwhat.dto.*;
import com.nilesh.whatbeatwhat.model.JudgeRequest;
import com.nilesh.whatbeatwhat.model.JudgeResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class GroqService {

    private final RestClient restClient;
    private final GroqConfig groqConfig;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public GroqService(RestClient restClient, GroqConfig groqConfig) {
        this.restClient = restClient;
        this.groqConfig = groqConfig;

    }

    public JudgeResponse judge(JudgeRequest request) {

        try {

            String systemPrompt = """
                    You are the judge of a game where two things face off and one must beat the other.
                    Given a current champion and a challenger, decide which one wins using logic,
                    common sense, mythology, anime, movies, games, science or creativity.

                    Respond ONLY in JSON.

                    {
                      "winner":"current",
                      "reason":"One short funny sentence."
                    }

                    or

                    {
                      "winner":"challenger",
                      "reason":"One short funny sentence."
                    }

                    Never explain anything else.
                    Never use markdown.
                    """;

            String userPrompt =
                    "Current Champion: " + request.getCurrent() +
                            "\nChallenger: " + request.getChallenger();

            GroqRequest groqRequest = new GroqRequest(
                    "llama-3.3-70b-versatile",
                    List.of(
                            new Message("system", systemPrompt),
                            new Message("user", userPrompt)
                    ),
                    0.3
            );

            GroqResponse groqResponse = restClient.post()
                    .uri(groqConfig.getApiUrl())
                    .header("Authorization", "Bearer " + groqConfig.getApiKey())
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(groqRequest)
                    .retrieve()
                    .body(GroqResponse.class);

            String json = groqResponse
                    .getChoices()
                    .get(0)
                    .getMessage()
                    .getContent();

            return objectMapper.readValue(json, JudgeResponse.class);

        } catch (Exception e) {

            e.printStackTrace();

            return new JudgeResponse(
                    "current",
                    "Something went wrong while talking to Groq."
            );
        }

    }

}