package com.ngo.inventory.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.inventory.entity.ClothesInventory;
import com.ngo.inventory.service.ClothesInventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/clothes-inventory")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ClothesInventoryController {

    private final ClothesInventoryService clothesInventoryService;

    // Create Clothes Inventory
    @PostMapping
    public ResponseEntity<ClothesInventory> saveClothes(
            @RequestBody ClothesInventory clothesInventory) {

        ClothesInventory savedClothes = clothesInventoryService.saveClothes(clothesInventory);
        return new ResponseEntity<>(savedClothes, HttpStatus.CREATED);
    }

    // Get All Clothes Inventory
    @GetMapping
    public ResponseEntity<List<ClothesInventory>> getAllClothes() {

        return ResponseEntity.ok(clothesInventoryService.getAllClothes());
    }

    // Get Clothes By ID
    @GetMapping("/{clothesId}")
    public ResponseEntity<ClothesInventory> getClothesById(
            @PathVariable Long clothesId) {

        return ResponseEntity.ok(clothesInventoryService.getClothesById(clothesId));
    }

    // Get Clothes By Inventory ID
    @GetMapping("/inventory/{inventoryId}")
    public ResponseEntity<ClothesInventory> getClothesByInventoryId(
            @PathVariable Long inventoryId) {

        return ResponseEntity.ok(clothesInventoryService.getClothesByInventoryId(inventoryId));
    }

    // Update Clothes
    @PutMapping("/{clothesId}")
    public ResponseEntity<ClothesInventory> updateClothes(
            @PathVariable Long clothesId,
            @RequestBody ClothesInventory clothesInventory) {

        ClothesInventory updatedClothes =
                clothesInventoryService.updateClothes(clothesId, clothesInventory);

        return ResponseEntity.ok(updatedClothes);
    }

    // Delete Clothes
    @DeleteMapping("/{clothesId}")
    public ResponseEntity<String> deleteClothes(
            @PathVariable Long clothesId) {

        clothesInventoryService.deleteClothes(clothesId);
        return ResponseEntity.ok("Clothes inventory deleted successfully.");
    }
}