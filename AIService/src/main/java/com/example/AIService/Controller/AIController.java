package com.example.AIService.Controller;



import com.example.AIService.DTO.ChatRequest;
import com.example.AIService.DTO.ChatResponse;
import com.example.AIService.Service.GeminiService;
import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://jasper-ship.github.io"
})
@RestController
@RequestMapping("/ai")
public class AIController {

    private final GeminiService geminiService;

    public AIController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {

        if (request.message() == null ||
                request.message().isBlank()) {
            throw new IllegalArgumentException(
                    "Message cannot be empty");
        }

        String answer = geminiService.askAI(
                request.message()
        );

        return new ChatResponse(answer);
    }
}
