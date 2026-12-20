package com.megha.a01hello;

import org.springframework.ai.tool.annotation.Tool;

public class CalculatorTools {

    @Tool(description = "Adds two numbers. Use this ONLY when the user asks to add "
            + "two specific numbers. Do NOT use for any other question.")
    public long add(long a, long b) {
        System.out.println("🔧 Tool called! add(" + a + ", " + b + ")");
        return a + b;
    }
}