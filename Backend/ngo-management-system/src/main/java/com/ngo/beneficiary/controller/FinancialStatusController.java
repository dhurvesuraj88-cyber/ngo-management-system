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

import com.ngo.beneficiary.dto.request.FinancialStatusRequest;
import com.ngo.beneficiary.dto.response.FinancialStatusResponse;
import com.ngo.beneficiary.service.FinancialStatusService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/financial-status")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FinancialStatusController {

    private final FinancialStatusService service;

    // Create
    @PostMapping
    public ResponseEntity<FinancialStatusResponse> create(@Valid @RequestBody FinancialStatusRequest request) {
        return new ResponseEntity<>(service.createFinancialStatus(request), HttpStatus.CREATED);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<FinancialStatusResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody FinancialStatusRequest request) {
        return ResponseEntity.ok(service.updateFinancialStatus(id, request));
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<FinancialStatusResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getFinancialStatusById(id));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<FinancialStatusResponse>> getAll() {
        return ResponseEntity.ok(service.getAllFinancialStatuss());
    }

    // Get all records for a specific beneficiary
    @GetMapping("/beneficiary/{beneficiaryId}")
    public ResponseEntity<List<FinancialStatusResponse>> getByBeneficiaryId(@PathVariable Long beneficiaryId) {
        return ResponseEntity.ok(service.getFinancialStatussByBeneficiaryId(beneficiaryId));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteFinancialStatus(id);
        return ResponseEntity.ok("FinancialStatus deleted successfully.");
    }
}
