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

import com.ngo.beneficiary.dto.request.BeneficiaryRegistrationRequest;
import com.ngo.beneficiary.dto.response.BeneficiaryRegistrationResponse;
import com.ngo.beneficiary.service.BeneficiaryRegistrationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BeneficiaryRegistrationController {

    private final BeneficiaryRegistrationService service;

    // Create
    @PostMapping
    public ResponseEntity<BeneficiaryRegistrationResponse> create(@Valid @RequestBody BeneficiaryRegistrationRequest request) {
        return new ResponseEntity<>(service.createBeneficiaryRegistration(request), HttpStatus.CREATED);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<BeneficiaryRegistrationResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody BeneficiaryRegistrationRequest request) {
        return ResponseEntity.ok(service.updateBeneficiaryRegistration(id, request));
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<BeneficiaryRegistrationResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getBeneficiaryRegistrationById(id));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<BeneficiaryRegistrationResponse>> getAll() {
        return ResponseEntity.ok(service.getAllBeneficiaryRegistrations());
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteBeneficiaryRegistration(id);
        return ResponseEntity.ok("BeneficiaryRegistration deleted successfully.");
    }
}
