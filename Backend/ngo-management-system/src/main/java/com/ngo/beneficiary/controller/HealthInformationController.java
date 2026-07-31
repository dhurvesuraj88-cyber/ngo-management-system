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

import com.ngo.beneficiary.dto.request.HealthInformationRequest;
import com.ngo.beneficiary.dto.response.HealthInformationResponse;
import com.ngo.beneficiary.service.HealthInformationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/health-information")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class HealthInformationController {

    private final HealthInformationService service;

    // Create
    @PostMapping
    public ResponseEntity<HealthInformationResponse> create(@Valid @RequestBody HealthInformationRequest request) {
        return new ResponseEntity<>(service.createHealthInformation(request), HttpStatus.CREATED);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<HealthInformationResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody HealthInformationRequest request) {
        return ResponseEntity.ok(service.updateHealthInformation(id, request));
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<HealthInformationResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getHealthInformationById(id));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<HealthInformationResponse>> getAll() {
        return ResponseEntity.ok(service.getAllHealthInformations());
    }

    // Get all records for a specific beneficiary
    @GetMapping("/beneficiary/{beneficiaryId}")
    public ResponseEntity<List<HealthInformationResponse>> getByBeneficiaryId(@PathVariable Long beneficiaryId) {
        return ResponseEntity.ok(service.getHealthInformationsByBeneficiaryId(beneficiaryId));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteHealthInformation(id);
        return ResponseEntity.ok("HealthInformation deleted successfully.");
    }
}
