package com.megha.a01hello.tools;

import org.springframework.ai.tool.annotation.Tool;

public class CalculatorTools {

    @Tool(description = "Adds two numbers. Use this ONLY when the user asks to add "
            + "two specific numbers. Do NOT use for any other question.")
    public long add(long a, long b) {
        System.out.println("🔧 Tool called! add(" + a + ", " + b + ")");
        return a + b;
    }

    @Tool(description = "Multiplies two numbers. Use this ONLY when the user asks "
            + "to multiply two specific numbers.")
    public long multiply(long a, long b) {
        System.out.println("🔧 Tool called! multiply(" + a + ", " + b + ")");
        return a * b;
    }

    @Tool(description = "Returns the current date and time. Use this when the user "
            + "asks about today's date or the current time.")
    public String getCurrentTime() {
        System.out.println("🔧 Tool called! getCurrentTime()");
        return java.time.LocalDateTime.now().toString();
    }
}