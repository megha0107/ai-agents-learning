package com.megha.a01_hello;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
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
}