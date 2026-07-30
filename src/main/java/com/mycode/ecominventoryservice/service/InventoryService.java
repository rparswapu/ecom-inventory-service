package com.mycode.ecominventoryservice.service;

import com.mycode.ecominventoryservice.entity.Inventory;
import com.mycode.ecominventoryservice.exception.InventoryNotFoundException;
import com.mycode.ecominventoryservice.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    public Inventory getInventoryById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new InventoryNotFoundException("Inventory not found with Id: "+id));
    }

    public Inventory updateQuantity(String productName, Integer quantity) {

        Inventory inventory = repository.findByProductName(productName)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        inventory.setQuantity(quantity);

        return repository.save(inventory);
    }

    public String saveInventories(List<Inventory> inventories) {

        repository.saveAll(inventories);

        return "All inventory records inserted successfully.";
    }
}
