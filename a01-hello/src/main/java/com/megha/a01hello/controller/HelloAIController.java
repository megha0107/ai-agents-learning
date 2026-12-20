package com.megha.a01hello.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloAIController {

    private final ChatClient chatClient;

    // Spring AI khud ChatClient.Builder deta hai (Ollama config ke saath)
    public HelloAIController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/hello")
    public String hello() {
        return chatClient.prompt()
                .user("What is meaning of hindi name Megha")
                .call()
                .content();
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String q) {
        return chatClient.prompt()
                .user(q)
                .call()
                .content();
    }

    @GetMapping("/ask-trader")
    public String askTrader(@RequestParam String q) {
        return chatClient.prompt()
                .system("You are a senior trading operations assistant at a bank. "
                        + "Answer in maximum 2 short lines. Use simple English.")
                .user(q)
                .call()
                .content();
    }
}