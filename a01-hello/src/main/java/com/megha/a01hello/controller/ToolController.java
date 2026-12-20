package com.megha.a01hello.controller;

import com.megha.a01hello.tools.CalculatorTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ToolController {

    private final ChatClient chatClient;

    public ToolController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/calc")
    public String calc(@RequestParam String q) {
        return chatClient.prompt()
                .system("You are a helpful assistant. "
                        + "For ANY arithmetic calculation, ALWAYS use the provided tools, "
                        + "never calculate yourself, even for simple numbers. "
                        + "For general knowledge questions, answer directly without tools. /no_think")
                .user(q)
                .tools(new CalculatorTools())   // 👈 AI ko tool diya
                .call()
                .content();
    }
}