package com.ngo.beneficiary.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.beneficiary.dto.request.SupportHistoryRequest;
import com.ngo.beneficiary.dto.response.SupportHistoryResponse;
import com.ngo.beneficiary.service.SupportHistoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/support-history")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SupportHistoryController {

    private final SupportHistoryService service;

    // Create
    @PostMapping
    public ResponseEntity<SupportHistoryResponse> create(@Valid @RequestBody SupportHistoryRequest request) {
        return new ResponseEntity<>(service.createSupportHistory(request), HttpStatus.CREATED);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<SupportHistoryResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody SupportHistoryRequest request) {
        return ResponseEntity.ok(service.updateSupportHistory(id, request));
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<SupportHistoryResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getSupportHistoryById(id));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<SupportHistoryResponse>> getAll() {
        return ResponseEntity.ok(service.getAllSupportHistories());
    }

    // Get all records for a specific beneficiary
    @GetMapping("/beneficiary/{beneficiaryId}")
    public ResponseEntity<List<SupportHistoryResponse>> getByBeneficiaryId(@PathVariable Long beneficiaryId) {
        return ResponseEntity.ok(service.getSupportHistoriesByBeneficiaryId(beneficiaryId));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteSupportHistory(id);
        return ResponseEntity.ok("SupportHistory deleted successfully.");
    }
}
