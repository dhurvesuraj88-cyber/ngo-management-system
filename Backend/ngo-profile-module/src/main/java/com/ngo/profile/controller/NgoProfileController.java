package com.ngo.profile.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ngo.profile.dto.request.*;
import com.ngo.profile.dto.response.*;
import com.ngo.profile.service.NgoProfileService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ngos")
@RequiredArgsConstructor
@Validated
public class NgoProfileController {

    private final NgoProfileService ngoProfileService;
  
    
    // ==========================
    // NGO
    
    @PostMapping
    public ResponseEntity<NgoResponse> createNgo(
            @Valid @RequestBody CreateNgoRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ngoProfileService.createNgo(request));
    }
    
    @PutMapping("/{ngoId}")
    public ResponseEntity<NgoResponse> updateNgo(
            @PathVariable Long ngoId,
            @Valid @RequestBody UpdateNgoRequest request) {

        return ResponseEntity.ok(
                ngoProfileService.updateNgo(ngoId, request));
    }
    
    @GetMapping("/{ngoId}")
    public ResponseEntity<NgoResponse> getNgo(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                ngoProfileService.getNgo(ngoId));
    }
    
    @GetMapping
    public ResponseEntity<List<NgoResponse>> getAllNgos() {

        return ResponseEntity.ok(
                ngoProfileService.getAllNgos());
    }
    
    @DeleteMapping("/{ngoId}")
    public ResponseEntity<Void> deleteNgo(
            @PathVariable Long ngoId) {

        ngoProfileService.deleteNgo(ngoId);

        return ResponseEntity.noContent().build();
    }
    // ==========================
    
    // ==========================
    // Registration
    
    @PostMapping("/{ngoId}/registration")
    public ResponseEntity<RegistrationResponse> createRegistration(
            @PathVariable Long ngoId,
            @Valid @RequestBody CreateRegistrationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ngoProfileService.createRegistration(ngoId, request));
    }
    
    @PutMapping("/{ngoId}/registration")
    public ResponseEntity<RegistrationResponse> updateRegistration(
            @PathVariable Long ngoId,
            @Valid @RequestBody UpdateRegistrationRequest request) {

        return ResponseEntity.ok(
                ngoProfileService.updateRegistration(ngoId, request));
    }
    
    @GetMapping("/{ngoId}/registration")
    public ResponseEntity<RegistrationResponse> getRegistration(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                ngoProfileService.getRegistration(ngoId));
    }
    
    
    // ==========================

    // ==========================
    // Tax Details
    
    @PostMapping("/{ngoId}/tax-details")
    public ResponseEntity<TaxDetailsResponse> createTaxDetails(
            @PathVariable Long ngoId,
            @Valid @RequestBody CreateTaxDetailsRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ngoProfileService.createTaxDetails(ngoId, request));
    }
    
    @PutMapping("/{ngoId}/tax-details")
    public ResponseEntity<TaxDetailsResponse> updateTaxDetails(
            @PathVariable Long ngoId,
            @Valid @RequestBody UpdateTaxDetailsRequest request) {

        return ResponseEntity.ok(
                ngoProfileService.updateTaxDetails(ngoId, request));
    }
    
    @GetMapping("/{ngoId}/tax-details")
    public ResponseEntity<TaxDetailsResponse> getTaxDetails(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                ngoProfileService.getTaxDetails(ngoId));
    }
    
    // ==========================

    // ==========================
    // Tax Exemption
    
    @PostMapping("/{ngoId}/tax-exemption")
    public ResponseEntity<TaxExemptionResponse> createTaxExemption(
            @PathVariable Long ngoId,
            @Valid @RequestBody CreateTaxExemptionRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ngoProfileService.createTaxExemption(ngoId, request));
    }
    
    @PutMapping("/{ngoId}/tax-exemption")
    public ResponseEntity<TaxExemptionResponse> updateTaxExemption(
            @PathVariable Long ngoId,
            @Valid @RequestBody UpdateTaxExemptionRequest request) {

        return ResponseEntity.ok(
                ngoProfileService.updateTaxExemption(ngoId, request));
    }
    
    @GetMapping("/{ngoId}/tax-exemption")
    public ResponseEntity<TaxExemptionResponse> getTaxExemption(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                ngoProfileService.getTaxExemption(ngoId));
    }
    // ==========================

    // ==========================
    // FCRA
    
    @PostMapping("/{ngoId}/fcra")
    public ResponseEntity<FcraResponse> createFcra(
            @PathVariable Long ngoId,
            @Valid @RequestBody CreateFcraRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ngoProfileService.createFcra(ngoId, request));
    }
    
    @PutMapping("/{ngoId}/fcra")
    public ResponseEntity<FcraResponse> updateFcra(
            @PathVariable Long ngoId,
            @Valid @RequestBody UpdateFcraRequest request) {

        return ResponseEntity.ok(
                ngoProfileService.updateFcra(ngoId, request));
    }
    
    @GetMapping("/{ngoId}/fcra")
    public ResponseEntity<FcraResponse> getFcra(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                ngoProfileService.getFcra(ngoId));
    }
    
    // ==========================

    // ==========================
    // Bank Accounts
    
    @PostMapping("/{ngoId}/bank-accounts")
    public ResponseEntity<BankAccountResponse> createBankAccount(
            @PathVariable Long ngoId,
            @Valid @RequestBody CreateBankAccountRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ngoProfileService.createBankAccount(ngoId, request));
    }
    
    @PutMapping("/{ngoId}/bank-accounts/{accountId}")
    public ResponseEntity<BankAccountResponse> updateBankAccount(
            @PathVariable Long ngoId,
            @PathVariable Long accountId,
            @Valid @RequestBody UpdateBankAccountRequest request) {

        return ResponseEntity.ok(
                ngoProfileService.updateBankAccount(ngoId, accountId, request));
    }
    
    @GetMapping("/{ngoId}/bank-accounts/{accountId}")
    public ResponseEntity<BankAccountResponse> getBankAccount(
            @PathVariable Long ngoId,
            @PathVariable Long accountId) {

        return ResponseEntity.ok(
                ngoProfileService.getBankAccount(ngoId, accountId));
    }
    
    @GetMapping("/{ngoId}/bank-accounts")
    public ResponseEntity<List<BankAccountResponse>> getAllBankAccounts(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                ngoProfileService.getAllBankAccounts(ngoId));
    }
    
    @DeleteMapping("/{ngoId}/bank-accounts/{accountId}")
    public ResponseEntity<Void> deleteBankAccount(
            @PathVariable Long ngoId,
            @PathVariable Long accountId) {

        ngoProfileService.deleteBankAccount(ngoId, accountId);

        return ResponseEntity.noContent().build();
    }
    // ==========================
    
    //Branch
    
    @PostMapping("/{ngoId}/branches")
    public ResponseEntity<BranchResponse> createBranch(
            @PathVariable Long ngoId,
            @Valid @RequestBody CreateBranchRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ngoProfileService.createBranch(ngoId, request));
    }
    
    @PutMapping("/{ngoId}/branches/{branchId}")
    public ResponseEntity<BranchResponse> updateBranch(
            @PathVariable Long ngoId,
            @PathVariable Long branchId,
            @Valid @RequestBody UpdateBranchRequest request) {

        return ResponseEntity.ok(
                ngoProfileService.updateBranch(ngoId, branchId, request));
    }
    
    
    @GetMapping("/{ngoId}/branches/{branchId}")
    public ResponseEntity<BranchResponse> getBranch(
            @PathVariable Long ngoId,
            @PathVariable Long branchId) {

        return ResponseEntity.ok(
                ngoProfileService.getBranch(ngoId, branchId));
    }
    
    @GetMapping("/{ngoId}/branches")
    public ResponseEntity<List<BranchResponse>> getAllBranches(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                ngoProfileService.getAllBranches(ngoId));
    }
    
    @DeleteMapping("/{ngoId}/branches/{branchId}")
    public ResponseEntity<Void> deleteBranch(
            @PathVariable Long ngoId,
            @PathVariable Long branchId) {

        ngoProfileService.deleteBranch(ngoId, branchId);

        return ResponseEntity.noContent().build();
    }
    
    //===============================
    //Complete ngo profile
    
    @GetMapping("/{ngoId}/complete-profile")
    public ResponseEntity<CompleteNgoProfileResponse> getCompleteProfile(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                ngoProfileService.getCompleteProfile(ngoId));
    }
    
    
    
    
}