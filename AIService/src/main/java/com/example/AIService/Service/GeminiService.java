
package com.example.AIService.Service;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class GeminiService {

    private final WebClient client;
    private final ObjectMapper mapper;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model}")
    private String model;

    public GeminiService(
            WebClient geminiWebClient,
            ObjectMapper mapper) {

        this.client = geminiWebClient;
        this.mapper = mapper;
    }

    public String askAI(String prompt) {

        try {

            Map<String, Object> request = Map.of(
                    "contents", new Object[]{
                            Map.of(
                                    "parts", new Object[]{
                                            Map.of("text", prompt)
                                    }
                            )
                    },
                    "generationConfig", Map.of(
                            "temperature", 0.4
                    )
            );

            String rawResponse = client.post()
                    .uri("/v1beta/models/{model}:generateContent", model)
                    .header("x-goog-api-key", apiKey)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            if (rawResponse == null) {
                throw new IllegalStateException(
                        "Empty response from Gemini");
            }

            JsonNode response = mapper.readTree(rawResponse);

            JsonNode text = response.path("candidates")
                    .path(0)
                    .path("content")
                    .path("parts")
                    .path(0)
                    .path("text");

            if (text.isMissingNode() || text.isNull()) {
                throw new IllegalStateException(
                        "Gemini returned no text: " + rawResponse);
            }

            return text.asString();

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Unable to get response from Gemini", e);
        }
    }
}
