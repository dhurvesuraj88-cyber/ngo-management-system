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

import com.ngo.beneficiary.dto.request.FamilyDetailsRequest;
import com.ngo.beneficiary.dto.response.FamilyDetailsResponse;
import com.ngo.beneficiary.service.FamilyDetailsService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/family-details")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FamilyDetailsController {

    private final FamilyDetailsService service;

    // Create
    @PostMapping
    public ResponseEntity<FamilyDetailsResponse> create(@Valid @RequestBody FamilyDetailsRequest request) {
        return new ResponseEntity<>(service.createFamilyDetails(request), HttpStatus.CREATED);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<FamilyDetailsResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody FamilyDetailsRequest request) {
        return ResponseEntity.ok(service.updateFamilyDetails(id, request));
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<FamilyDetailsResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getFamilyDetailsById(id));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<FamilyDetailsResponse>> getAll() {
        return ResponseEntity.ok(service.getAllFamilyDetailss());
    }

    // Get all records for a specific beneficiary
    @GetMapping("/beneficiary/{beneficiaryId}")
    public ResponseEntity<List<FamilyDetailsResponse>> getByBeneficiaryId(@PathVariable Long beneficiaryId) {
        return ResponseEntity.ok(service.getFamilyDetailssByBeneficiaryId(beneficiaryId));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteFamilyDetails(id);
        return ResponseEntity.ok("FamilyDetails deleted successfully.");
    }
}
