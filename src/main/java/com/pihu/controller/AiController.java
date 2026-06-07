package com.pihu.controller;

import com.pihu.service.OllamaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AiController {

    private final OllamaService ollamaService;

    @PostMapping
    public String chat(@RequestBody ChatRequest req) {
        return ollamaService.ask(req.getMessage());
    }

    @PostMapping("/command")
    public String command(@RequestBody ChatRequest req) {
        return ollamaService.processCommand(req.getMessage());
    }
}