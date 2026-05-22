package com.nainataara.backend.client;

import com.nainataara.backend.dto.ChatRequest;
import com.nainataara.backend.dto.ChatResponse;
import com.nainataara.backend.dto.RecommendRequest;
import com.nainataara.backend.dto.RecommendResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Component
public class NainaAiClient {

    private final RestTemplate restTemplate;
    private final String aiServiceUrl;

    public NainaAiClient(RestTemplateBuilder builder, @Value("${ai.service.url}") String aiServiceUrl) {
        this.restTemplate = builder
                .setConnectTimeout(Duration.ofSeconds(5))
                .setReadTimeout(Duration.ofSeconds(30))
                .build();
        this.aiServiceUrl = aiServiceUrl;
    }

    public ChatResponse chat(ChatRequest request) {
        String url = aiServiceUrl + "/api/chat";
        try {
            ResponseEntity<ChatResponse> response = restTemplate.postForEntity(url, request, ChatResponse.class);
            return response.getBody();
        } catch (RestClientException e) {
            ChatResponse fallback = new ChatResponse();
            fallback.setResponse("I'm sorry, I'm currently unable to communicate with my AI services. Please try again shortly. In the meantime, remember to take a screen break!");
            fallback.setSessionId(request.getSessionId() != null ? request.getSessionId() : "fallback-session");
            return fallback;
        }
    }

    public RecommendResponse recommend(RecommendRequest request) {
        String url = aiServiceUrl + "/api/recommend";
        try {
            ResponseEntity<RecommendResponse> response = restTemplate.postForEntity(url, request, RecommendResponse.class);
            return response.getBody();
        } catch (RestClientException e) {
            throw new RuntimeException("Failed to fetch recommendations from AI Service: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> checkHealth() {
        String url = aiServiceUrl + "/health";
        try {
            ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
            return response.getBody() != null ? (Map<String, Object>) response.getBody() : new HashMap<>();
        } catch (RestClientException e) {
            Map<String, Object> errorHealth = new HashMap<>();
            errorHealth.put("status", "DOWN");
            errorHealth.put("error", e.getMessage());
            return errorHealth;
        }
    }
}
