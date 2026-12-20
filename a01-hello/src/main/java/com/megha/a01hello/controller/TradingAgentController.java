package com.megha.a01hello.controller;

import com.megha.a01hello.TradingTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TradingAgentController {

    private final ChatClient chatClient;

    public TradingAgentController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/trade")
    public String ask(@RequestParam String q) {
        return chatClient.prompt()
                .system("You are a trading operations assistant. "
                        + "ALWAYS use the tools to look up orders and clients, "
                        + "never guess or invent data. "
                        + "If data is not found, say so clearly. "
                        + "Answer in short, clear sentences. /no_think")
                .user(q)
                .tools(new TradingTools())
                .call()
                .content();
    }
}

/*
Test using below
 * http://localhost:8080/trade?q=Which client placed order 101?
 * http://localhost:8080/trade?q=Why was order 103 rejected and which desk is the client from?
 * http://localhost:8080/trade?q=Show all rejected orders with client names
 * http://localhost:8080/trade?q=What is the status of order 999?
 *
 *
 * Sawaal 1 mein dhyan do: aapne AI ko kabhi nahi bataya ki pehle order laao aur phir client. AI ne khud samjha:
 * "Client ka naam chahiye, lekin mere paas sirf order ID hai"
 * "Pehle getOrder se clientId nikaalta hoon"
 * "Ab getClient(C1) se naam laata hoon"
 * Yahi agent hai: soch → tool → result dekho → phir soch → agla tool. 🔄
 * Sawaal 4 bhi important hai: kya AI imaandari se bolta hai "order nahi mila", ya kuch bana ke batata hai? Bank mein ye bahut critical hai.
 */