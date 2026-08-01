package com.ngo.inventory.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.inventory.entity.InventoryReturn;
import com.ngo.inventory.enums.ReturnCondition;
import com.ngo.inventory.enums.ReturnStatus;
import com.ngo.inventory.service.InventoryReturnService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inventory-returns")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InventoryReturnController {

    private final InventoryReturnService returnService;

    @PostMapping
    public ResponseEntity<InventoryReturn> createReturn(
            @RequestBody InventoryReturn inventoryReturn) {

        return new ResponseEntity<>(
                returnService.createReturn(inventoryReturn),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InventoryReturn>> getAllReturns() {
        return ResponseEntity.ok(returnService.getAllReturns());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryReturn> getReturnById(
            @PathVariable Long id) {

        return ResponseEntity.ok(returnService.getReturnById(id));
    }

    @GetMapping("/number/{returnNumber}")
    public ResponseEntity<InventoryReturn> getByReturnNumber(
            @PathVariable String returnNumber) {

        return ResponseEntity.ok(
                returnService.getReturnByNumber(returnNumber));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<InventoryReturn>> getByStatus(
            @PathVariable ReturnStatus status) {

        return ResponseEntity.ok(
                returnService.getReturnsByStatus(status));
    }

    @GetMapping("/condition/{condition}")
    public ResponseEntity<List<InventoryReturn>> getByCondition(
            @PathVariable ReturnCondition condition) {

        return ResponseEntity.ok(
                returnService.getReturnsByCondition(condition));
    }

    @GetMapping("/issue/{issueId}")
    public ResponseEntity<List<InventoryReturn>> getByIssue(
            @PathVariable Long issueId) {

        return ResponseEntity.ok(
                returnService.getReturnsByIssue(issueId));
    }

    @GetMapping("/returned-by/{returnedBy}")
    public ResponseEntity<List<InventoryReturn>> getByReturnedBy(
            @PathVariable Long returnedBy) {

        return ResponseEntity.ok(
                returnService.getReturnsByReturnedBy(returnedBy));
    }

    @GetMapping("/date/{returnDate}")
    public ResponseEntity<List<InventoryReturn>> getByDate(
            @PathVariable LocalDate returnDate) {

        return ResponseEntity.ok(
                returnService.getReturnsByDate(returnDate));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryReturn> updateReturn(
            @PathVariable Long id,
            @RequestBody InventoryReturn inventoryReturn) {

        return ResponseEntity.ok(
                returnService.updateReturn(id, inventoryReturn));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReturn(
            @PathVariable Long id) {

        returnService.deleteReturn(id);

        return ResponseEntity.ok("Inventory return deleted successfully.");
    }
}