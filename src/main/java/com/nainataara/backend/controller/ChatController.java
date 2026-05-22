package com.nainataara.backend.controller;

import com.nainataara.backend.client.NainaAiClient;
import com.nainataara.backend.dto.ChatRequest;
import com.nainataara.backend.dto.ChatResponse;
import com.nainataara.backend.dto.RecommendRequest;
import com.nainataara.backend.dto.RecommendResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final NainaAiClient nainaAiClient;

    public ChatController(NainaAiClient nainaAiClient) {
        this.nainaAiClient = nainaAiClient;
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request) {
        ChatResponse response = nainaAiClient.chat(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/recommend")
    public ResponseEntity<RecommendResponse> recommend(@Valid @RequestBody RecommendRequest request) {
        RecommendResponse response = nainaAiClient.recommend(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> healthInfo = new HashMap<>();
        healthInfo.put("status", "UP");
        healthInfo.put("service", "nainataara-backend");
        
        // Fetch health from FastAPI AI service
        Map<String, Object> aiHealth = nainaAiClient.checkHealth();
        healthInfo.put("ai_service", aiHealth);
        
        return ResponseEntity.ok(healthInfo);
    }
}
