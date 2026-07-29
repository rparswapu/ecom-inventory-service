package com.mycode.ecominventoryservice.control;

import com.mycode.ecominventoryservice.entity.Inventory;
import com.mycode.ecominventoryservice.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public Inventory getInventory(@PathVariable Long id) throws Exception{
        throw new Exception("Inventory Service is Down");
        //return service.getInventoryById(id);
    }

    @PutMapping("/quantity/{productName}")
    public Inventory updateQuantity(@PathVariable String productName,
                                    @RequestParam Integer quantity) {
        return service.updateQuantity(productName, quantity);
    }

    @PostMapping("/bulk")
    public String saveInventories(@RequestBody List<Inventory> inventories) {
        return service.saveInventories(inventories);
    }
}
