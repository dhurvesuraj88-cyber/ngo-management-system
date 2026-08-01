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

import com.ngo.beneficiary.dto.request.EducationDetailsRequest;
import com.ngo.beneficiary.dto.response.EducationDetailsResponse;
import com.ngo.beneficiary.service.EducationDetailsService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/education-details")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EducationDetailsController {

    private final EducationDetailsService service;

    // Create
    @PostMapping
    public ResponseEntity<EducationDetailsResponse> create(@Valid @RequestBody EducationDetailsRequest request) {
        return new ResponseEntity<>(service.createEducationDetails(request), HttpStatus.CREATED);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<EducationDetailsResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody EducationDetailsRequest request) {
        return ResponseEntity.ok(service.updateEducationDetails(id, request));
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<EducationDetailsResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEducationDetailsById(id));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<EducationDetailsResponse>> getAll() {
        return ResponseEntity.ok(service.getAllEducationDetailss());
    }

    // Get all records for a specific beneficiary
    @GetMapping("/beneficiary/{beneficiaryId}")
    public ResponseEntity<List<EducationDetailsResponse>> getByBeneficiaryId(@PathVariable Long beneficiaryId) {
        return ResponseEntity.ok(service.getEducationDetailssByBeneficiaryId(beneficiaryId));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteEducationDetails(id);
        return ResponseEntity.ok("EducationDetails deleted successfully.");
    }
}
