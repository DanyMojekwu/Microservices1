package com.example.orderapplication.service;

import com.example.orderapplication.dto.OrderRequest;
import com.example.orderapplication.entity.Order;
import com.example.orderapplication.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final WebClient webClient;

    public Order placeOrder(OrderRequest request) {

        // 1. Validate user
        Map response = webClient.get()
                .uri("http://localhost:8081/users/{id}/validate", request.getUserId())
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        if (response == null || !(Boolean) response.get("valid")) {
            throw new RuntimeException("Invalid user");
        }

        // 2. Check inventory
        Map inventoryResponse = webClient.post()
                .uri("http://localhost:8082/inventory/check-and-reduce")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        if (inventoryResponse == null || !(Boolean) inventoryResponse.get("success")) {
            throw new RuntimeException("Out of stock");
        }

        // 3. Save order
        Order order = new Order(
                null,
                request.getUserId(),
                request.getProductId(),
                request.getQuantity(),
                "CREATED"
        );

        return orderRepository.save(order);
    }
}

