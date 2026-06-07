package com.pihu.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

@Service
public class OllamaService {

    @Value("${pihu.ollama.url}")
    private String ollamaUrl;

    @Value("${pihu.ollama.model}")
    private String model;

    private final WebClient webClient = WebClient.create();

    public String ask(String prompt) {
        Map<String, Object> body = Map.of(
                "model", model,
                "prompt", "You are PIHU, a personal AI assistant. " + prompt,
                "stream", false
        );

        return webClient.post()
                .uri(ollamaUrl + "/api/generate")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .map(res -> (String) res.get("response"))
                .block();
    }

    public String processCommand(String command) {
        String prompt = """
            User command: %s
            Identify intent: open_app, find_file, search_job, check_mail, or general_chat
            Reply with action and parameters in JSON.
            """.formatted(command);
        return ask(prompt);
    }
}