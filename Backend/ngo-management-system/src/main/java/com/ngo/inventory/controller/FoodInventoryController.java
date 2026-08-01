package com.ngo.inventory.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.inventory.entity.FoodInventory;
import com.ngo.inventory.service.FoodInventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/food-inventory")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class FoodInventoryController {

    private final FoodInventoryService service;

    @PostMapping
    public ResponseEntity<FoodInventory> saveFood(
            @RequestBody FoodInventory foodInventory) {

        return new ResponseEntity<>(
                service.saveFood(foodInventory),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FoodInventory>> getAllFood() {
        return ResponseEntity.ok(service.getAllFood());
    }

    @GetMapping("/{foodId}")
    public ResponseEntity<FoodInventory> getFoodById(
            @PathVariable Long foodId) {

        return ResponseEntity.ok(service.getFoodById(foodId));
    }

    @GetMapping("/inventory/{inventoryId}")
    public ResponseEntity<FoodInventory> getFoodByInventoryId(
            @PathVariable Long inventoryId) {

        return ResponseEntity.ok(service.getFoodByInventoryId(inventoryId));
    }

    @PutMapping("/{foodId}")
    public ResponseEntity<FoodInventory> updateFood(
            @PathVariable Long foodId,
            @RequestBody FoodInventory foodInventory) {

        return ResponseEntity.ok(
                service.updateFood(foodId, foodInventory));
    }

    @DeleteMapping("/{foodId}")
    public ResponseEntity<String> deleteFood(
            @PathVariable Long foodId) {

        service.deleteFood(foodId);

        return ResponseEntity.ok("Food inventory deleted successfully.");
    }
}