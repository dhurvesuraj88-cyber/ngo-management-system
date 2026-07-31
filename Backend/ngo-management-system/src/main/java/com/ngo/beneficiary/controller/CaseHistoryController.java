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

import com.ngo.beneficiary.dto.request.CaseHistoryRequest;
import com.ngo.beneficiary.dto.response.CaseHistoryResponse;
import com.ngo.beneficiary.service.CaseHistoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/case-history")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CaseHistoryController {

    private final CaseHistoryService service;

    // Create
    @PostMapping
    public ResponseEntity<CaseHistoryResponse> create(@Valid @RequestBody CaseHistoryRequest request) {
        return new ResponseEntity<>(service.createCaseHistory(request), HttpStatus.CREATED);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<CaseHistoryResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody CaseHistoryRequest request) {
        return ResponseEntity.ok(service.updateCaseHistory(id, request));
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<CaseHistoryResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCaseHistoryById(id));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<CaseHistoryResponse>> getAll() {
        return ResponseEntity.ok(service.getAllCaseHistories());
    }

    // Get all records for a specific beneficiary
    @GetMapping("/beneficiary/{beneficiaryId}")
    public ResponseEntity<List<CaseHistoryResponse>> getByBeneficiaryId(@PathVariable Long beneficiaryId) {
        return ResponseEntity.ok(service.getCaseHistoriesByBeneficiaryId(beneficiaryId));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteCaseHistory(id);
        return ResponseEntity.ok("CaseHistory deleted successfully.");
    }
}
