package com.ngo.inventory.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.inventory.entity.EquipmentInventory;
import com.ngo.inventory.service.EquipmentInventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/equipment-inventory")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EquipmentInventoryController {

    private final EquipmentInventoryService service;

    @PostMapping
    public ResponseEntity<EquipmentInventory> saveEquipment(
            @RequestBody EquipmentInventory equipment) {

        return new ResponseEntity<>(
                service.saveEquipment(equipment),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EquipmentInventory>> getAllEquipment() {

        return ResponseEntity.ok(service.getAllEquipment());
    }

    @GetMapping("/{equipmentId}")
    public ResponseEntity<EquipmentInventory> getById(
            @PathVariable Long equipmentId) {

        return ResponseEntity.ok(
                service.getEquipmentById(equipmentId));
    }

    @GetMapping("/inventory/{inventoryId}")
    public ResponseEntity<EquipmentInventory> getByInventoryId(
            @PathVariable Long inventoryId) {

        return ResponseEntity.ok(
                service.getEquipmentByInventoryId(inventoryId));
    }

    @PutMapping("/{equipmentId}")
    public ResponseEntity<EquipmentInventory> updateEquipment(
            @PathVariable Long equipmentId,
            @RequestBody EquipmentInventory equipment) {

        return ResponseEntity.ok(
                service.updateEquipment(equipmentId, equipment));
    }

    @DeleteMapping("/{equipmentId}")
    public ResponseEntity<String> deleteEquipment(
            @PathVariable Long equipmentId) {

        service.deleteEquipment(equipmentId);

        return ResponseEntity.ok("Equipment deleted successfully.");
    }
}