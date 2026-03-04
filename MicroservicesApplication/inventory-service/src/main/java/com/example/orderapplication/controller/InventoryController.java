package com.example.orderapplication.controller;

import com.example.orderapplication.dto.InventoryRequest;
import com.example.orderapplication.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/check-and-reduce")
    public Map<String, Boolean> checkAndReduce(@RequestBody InventoryRequest request) {
        boolean success = inventoryService
                .checkAndReduceStock(request.getProductId(), request.getQuantity());

        return Map.of("success", success);
    }
}

