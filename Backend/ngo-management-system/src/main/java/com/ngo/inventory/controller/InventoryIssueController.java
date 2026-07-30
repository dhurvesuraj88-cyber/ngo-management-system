package com.ngo.inventory.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.inventory.entity.InventoryIssue;
import com.ngo.inventory.enums.IssueStatus;
import com.ngo.inventory.enums.IssueType;
import com.ngo.inventory.service.InventoryIssueService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inventory-issues")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InventoryIssueController {

    private final InventoryIssueService issueService;

    @PostMapping
    public ResponseEntity<InventoryIssue> createIssue(@RequestBody InventoryIssue issue) {
        return new ResponseEntity<>(issueService.createIssue(issue), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InventoryIssue>> getAllIssues() {
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryIssue> getIssueById(@PathVariable Long id) {
        return ResponseEntity.ok(issueService.getIssueById(id));
    }

    @GetMapping("/number/{issueNumber}")
    public ResponseEntity<InventoryIssue> getIssueByNumber(@PathVariable String issueNumber) {
        return ResponseEntity.ok(issueService.getIssueByNumber(issueNumber));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<InventoryIssue>> getByStatus(@PathVariable IssueStatus status) {
        return ResponseEntity.ok(issueService.getIssueByStatus(status));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<InventoryIssue>> getByType(@PathVariable IssueType type) {
        return ResponseEntity.ok(issueService.getIssueByType(type));
    }

    @GetMapping("/inventory/{inventoryId}")
    public ResponseEntity<List<InventoryIssue>> getByInventory(@PathVariable Long inventoryId) {
        return ResponseEntity.ok(issueService.getIssueByInventory(inventoryId));
    }

    @GetMapping("/issued-to/{issuedToId}")
    public ResponseEntity<List<InventoryIssue>> getByIssuedTo(@PathVariable Long issuedToId) {
        return ResponseEntity.ok(issueService.getIssueByIssuedTo(issuedToId));
    }

    @GetMapping("/date/{issueDate}")
    public ResponseEntity<List<InventoryIssue>> getByDate(@PathVariable LocalDate issueDate) {
        return ResponseEntity.ok(issueService.getIssueByDate(issueDate));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryIssue> updateIssue(@PathVariable Long id,
                                                      @RequestBody InventoryIssue issue) {
        return ResponseEntity.ok(issueService.updateIssue(id, issue));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIssue(@PathVariable Long id) {

        issueService.deleteIssue(id);

        return ResponseEntity.ok("Inventory issue deleted successfully.");
    }

}