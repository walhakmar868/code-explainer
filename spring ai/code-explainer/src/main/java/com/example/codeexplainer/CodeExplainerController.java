package com.example.codeexplainer;

import org.springframework.ai.chat.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class CodeExplainerController {

    private final ChatClient chatClient;

    public CodeExplainerController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/explain")
    public Map<String, String> explainCode(@RequestBody Map<String, String> payload) {
        String code = payload.get("code");
        String prompt = "Explain the following code concisely and clearly:\n\n" + code;
        try {
            System.out.println("Calling Ollama with prompt: " + prompt);
            String response = chatClient.call(prompt);
            System.out.println("Received response: " + response);
            return Map.of("explanation", response);
        } catch (Exception e) {
            return Map.of("explanation", "Error processing request: " + e.getMessage());
        }
    }
}
