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

import com.ngo.beneficiary.dto.request.BeneficiaryDocumentRequest;
import com.ngo.beneficiary.dto.response.BeneficiaryDocumentResponse;
import com.ngo.beneficiary.service.BeneficiaryDocumentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/beneficiary-documents")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BeneficiaryDocumentController {

    private final BeneficiaryDocumentService service;

    // Create
    @PostMapping
    public ResponseEntity<BeneficiaryDocumentResponse> create(@Valid @RequestBody BeneficiaryDocumentRequest request) {
        return new ResponseEntity<>(service.createBeneficiaryDocument(request), HttpStatus.CREATED);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<BeneficiaryDocumentResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody BeneficiaryDocumentRequest request) {
        return ResponseEntity.ok(service.updateBeneficiaryDocument(id, request));
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<BeneficiaryDocumentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getBeneficiaryDocumentById(id));
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<BeneficiaryDocumentResponse>> getAll() {
        return ResponseEntity.ok(service.getAllBeneficiaryDocuments());
    }

    // Get all records for a specific beneficiary
    @GetMapping("/beneficiary/{beneficiaryId}")
    public ResponseEntity<List<BeneficiaryDocumentResponse>> getByBeneficiaryId(@PathVariable Long beneficiaryId) {
        return ResponseEntity.ok(service.getBeneficiaryDocumentsByBeneficiaryId(beneficiaryId));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteBeneficiaryDocument(id);
        return ResponseEntity.ok("BeneficiaryDocument deleted successfully.");
    }
}
