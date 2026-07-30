package com.mycode.ecominventoryservice.control;

import com.mycode.ecominventoryservice.entity.Inventory;
import com.mycode.ecominventoryservice.exception.ErrorResponse;
import com.mycode.ecominventoryservice.exception.InventoryNotFoundException;
import com.mycode.ecominventoryservice.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getInventory(@PathVariable Long id) throws Exception{
        //throw new Exception("Inventory Service is Down"); -> it is written to test retry mechanism
            Inventory inventory = service.getInventoryById(id);
            return ResponseEntity.ok(inventory);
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

/*
    // Exception handler for this particular controller class, , but it will catch only  InventoryNotFoundException
    @ExceptionHandler(InventoryNotFoundException.class)
    public ResponseEntity<?> handleInventoryNotFoundException(InventoryNotFoundException ex){
        ErrorResponse errorResponse = new ErrorResponse(LocalDateTime.now(), ex.getMessage(), "Product Not Found");
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);

    }*/

}
