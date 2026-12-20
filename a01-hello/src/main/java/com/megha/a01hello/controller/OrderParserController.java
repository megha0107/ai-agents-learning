package com.megha.a01hello.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderParserController {

    // Ye hamara Java object hai jisme AI ka jawab aayega
    record Order(String side, int quantity, String symbol, String orderType) {}

    private final ChatClient chatClient;

    public OrderParserController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }


    @GetMapping("/parse")
    public Order parse(@RequestParam String text) {
        Order order = chatClient.prompt()
                .system("You extract trade orders from text. "
                        + "side must be BUY or SELL. "
                        + "orderType must be MARKET or LIMIT. "
                        + "Return ONLY JSON, no extra text.")
                .user(text)
                .options(OllamaChatOptions.builder()
                        .format("json"))
                .call()
                .entity(Order.class);

        System.out.println("Parsed order: " + order);
        return order;
    }
}