package com.example.orderapplication.service;

import com.example.orderapplication.entity.Inventory;
import com.example.orderapplication.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    @Transactional
    public boolean checkAndReduceStock(Long productId, int quantity) {
        Inventory inventory = inventoryRepository
                .findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (inventory.getStock() < quantity) {
            return false;
        }

        inventory.setStock(inventory.getStock() - quantity);
        inventoryRepository.save(inventory);
        return true;
    }
}

