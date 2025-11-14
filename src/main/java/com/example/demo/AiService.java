package com.example.demo;



import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiService {

    private final RestTemplate restTemplate;

    @Value("${openrouter.api.key}")
    private String openRouterApiKey;

    public String getAiResponse(String userPrompt) {
        String url = "https://openrouter.ai/api/v1/chat/completions";

        OpenRouterRequest request = new OpenRouterRequest(
                "openai/gpt-4o-mini",
                List.of(Map.of("role", "user", "content", userPrompt))
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openRouterApiKey);

        HttpEntity<OpenRouterRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<OpenRouterResponse> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                OpenRouterResponse.class
        );

        return response.getBody()
                .getChoices()
                .get(0)
                .getMessage()
                .getContent();
    }
}
