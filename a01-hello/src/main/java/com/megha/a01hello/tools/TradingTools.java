package com.megha.a01hello;

import org.springframework.ai.tool.annotation.Tool;
import java.util.List;
import java.util.Map;

public class TradingTools {

    record Order(String orderId, String clientId, String symbol, String side,
                 int quantity, String status, String rejectReason) {}

    record Client(String clientId, String name, String desk) {}

    // Mock data (asli system mein ye DB ya OMS API se aata)
    private final Map<String, Order> orders = Map.of(
            "101", new Order("101", "C1", "AAPL", "BUY", 100, "BOOKED", null),
            "102", new Order("102", "C2", "TSLA", "SELL", 250, "BOOKED", null),
            "103", new Order("103", "C1", "MSFT", "BUY", 500, "REJECTED", "Credit limit exceeded"),
            "104", new Order("104", "C3", "GOOGL", "BUY", 75, "REJECTED", "Missing static data for account")
    );

    private final Map<String, Client> clients = Map.of(
            "C1", new Client("C1", "Alpha Capital", "Equities"),
            "C2", new Client("C2", "Beta Investments", "Derivatives"),
            "C3", new Client("C3", "Gamma Fund", "Equities")
    );

    @Tool(description = "Get order details by order ID: client ID, symbol, side, "
            + "quantity, status and reject reason if rejected.")
    public Order getOrder(String orderId) {
        System.out.println("🔧 getOrder(" + orderId + ")");
        return orders.get(orderId);
    }

    @Tool(description = "Get client details (name and desk) by client ID. "
            + "Client ID can be found in the order details.")
    public Client getClient(String clientId) {
        System.out.println("🔧 getClient(" + clientId + ")");
        return clients.get(clientId);
    }

    @Tool(description = "Get all orders that have a given status, "
            + "for example BOOKED or REJECTED.")
    public List<Order> getOrdersByStatus(String status) {
        System.out.println("🔧 getOrdersByStatus(" + status + ")");
        return orders.values().stream()
                .filter(o -> o.status().equalsIgnoreCase(status))
                .toList();
    }
}