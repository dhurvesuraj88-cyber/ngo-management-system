package com.ngo.dashboard.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ngo.dashboard.entity.BeneficiaryMaster;
import com.ngo.dashboard.service.BeneficiaryMasterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/dash/beneficiaries")
@RequiredArgsConstructor
@Validated
@CrossOrigin("*")
public class BeneficiaryMasterController {

    private final BeneficiaryMasterService service;

    @PostMapping
    public ResponseEntity<BeneficiaryMaster> saveBeneficiary(
            @Valid @RequestBody BeneficiaryMaster beneficiary) {

        return new ResponseEntity<>(service.saveBeneficiary(beneficiary), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BeneficiaryMaster>> getAllBeneficiaries() {

        return ResponseEntity.ok(service.getAllBeneficiaries());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BeneficiaryMaster> getBeneficiaryById(@PathVariable Long id) {

        return ResponseEntity.ok(service.getBeneficiaryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BeneficiaryMaster> updateBeneficiary(
            @PathVariable Long id,
            @Valid @RequestBody BeneficiaryMaster beneficiary) {

        return ResponseEntity.ok(service.updateBeneficiary(id, beneficiary));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBeneficiary(@PathVariable Long id) {

        service.deleteBeneficiary(id);

        return ResponseEntity.ok("Beneficiary deleted successfully.");
    }
}