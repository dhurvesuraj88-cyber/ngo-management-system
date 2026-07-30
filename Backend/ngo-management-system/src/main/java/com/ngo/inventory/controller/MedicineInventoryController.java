package com.ngo.inventory.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.inventory.entity.MedicineInventory;
import com.ngo.inventory.service.MedicineInventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/medicine-inventory")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class MedicineInventoryController {

    private final MedicineInventoryService service;

    @PostMapping
    public ResponseEntity<MedicineInventory> saveMedicine(
            @RequestBody MedicineInventory medicine) {

        return new ResponseEntity<>(
                service.saveMedicine(medicine),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MedicineInventory>> getAllMedicines() {

        return ResponseEntity.ok(service.getAllMedicines());
    }

    @GetMapping("/{medicineId}")
    public ResponseEntity<MedicineInventory> getMedicineById(
            @PathVariable Long medicineId) {

        return ResponseEntity.ok(service.getMedicineById(medicineId));
    }

    @GetMapping("/inventory/{inventoryId}")
    public ResponseEntity<MedicineInventory> getMedicineByInventoryId(
            @PathVariable Long inventoryId) {

        return ResponseEntity.ok(
                service.getMedicineByInventoryId(inventoryId));
    }

    @PutMapping("/{medicineId}")
    public ResponseEntity<MedicineInventory> updateMedicine(
            @PathVariable Long medicineId,
            @RequestBody MedicineInventory medicine) {

        return ResponseEntity.ok(
                service.updateMedicine(medicineId, medicine));
    }

    @DeleteMapping("/{medicineId}")
    public ResponseEntity<String> deleteMedicine(
            @PathVariable Long medicineId) {

        service.deleteMedicine(medicineId);

        return ResponseEntity.ok("Medicine deleted successfully.");
    }
}