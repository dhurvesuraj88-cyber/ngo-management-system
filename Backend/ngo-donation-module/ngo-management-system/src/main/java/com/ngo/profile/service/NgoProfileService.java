package com.ngo.profile.service;

import java.util.List;

import com.ngo.profile.dto.request.CreateBankAccountRequest;
import com.ngo.profile.dto.request.CreateBranchRequest;
import com.ngo.profile.dto.request.CreateFcraRequest;
import com.ngo.profile.dto.request.CreateNgoRequest;
import com.ngo.profile.dto.request.CreateRegistrationRequest;
import com.ngo.profile.dto.request.CreateTaxDetailsRequest;
import com.ngo.profile.dto.request.CreateTaxExemptionRequest;
import com.ngo.profile.dto.request.UpdateBankAccountRequest;
import com.ngo.profile.dto.request.UpdateBranchRequest;
import com.ngo.profile.dto.request.UpdateFcraRequest;
import com.ngo.profile.dto.request.UpdateNgoRequest;
import com.ngo.profile.dto.request.UpdateRegistrationRequest;
import com.ngo.profile.dto.request.UpdateTaxDetailsRequest;
import com.ngo.profile.dto.request.UpdateTaxExemptionRequest;
import com.ngo.profile.dto.response.BankAccountResponse;
import com.ngo.profile.dto.response.BranchResponse;
import com.ngo.profile.dto.response.CompleteNgoProfileResponse;
import com.ngo.profile.dto.response.FcraResponse;
import com.ngo.profile.dto.response.NgoResponse;
import com.ngo.profile.dto.response.RegistrationResponse;
import com.ngo.profile.dto.response.TaxDetailsResponse;
import com.ngo.profile.dto.response.TaxExemptionResponse;

public interface NgoProfileService {

    // ==========================
    // NGO
    // ==========================

    NgoResponse createNgo(CreateNgoRequest request);

    NgoResponse updateNgo(Long ngoId, UpdateNgoRequest request);

    NgoResponse getNgo(Long ngoId);

    List<NgoResponse> getAllNgos();

    void deleteNgo(Long ngoId);

    // ==========================
    // Registration
    // ==========================

    RegistrationResponse createRegistration(Long ngoId, CreateRegistrationRequest request);

    RegistrationResponse updateRegistration(Long ngoId, UpdateRegistrationRequest request);

    RegistrationResponse getRegistration(Long ngoId);

    // ==========================
    // Tax Details
    // ==========================

    TaxDetailsResponse createTaxDetails(Long ngoId, CreateTaxDetailsRequest request);

    TaxDetailsResponse updateTaxDetails(Long ngoId, UpdateTaxDetailsRequest request);

    TaxDetailsResponse getTaxDetails(Long ngoId);

    // ==========================
    // Tax Exemption
    // ==========================

    TaxExemptionResponse createTaxExemption(Long ngoId, CreateTaxExemptionRequest request);

    TaxExemptionResponse updateTaxExemption(Long ngoId, UpdateTaxExemptionRequest request);

    TaxExemptionResponse getTaxExemption(Long ngoId);

    // ==========================
    // FCRA
    // ==========================

    FcraResponse createFcra(Long ngoId, CreateFcraRequest request);

    FcraResponse updateFcra(Long ngoId, UpdateFcraRequest request);

    FcraResponse getFcra(Long ngoId);

    // ==========================
    // Bank Account
    // ==========================

    BankAccountResponse createBankAccount(Long ngoId, CreateBankAccountRequest request);

    BankAccountResponse updateBankAccount(Long ngoId,
                                          Long accountId,
                                          UpdateBankAccountRequest request);

    BankAccountResponse getBankAccount(Long ngoId,
                                       Long accountId);

    List<BankAccountResponse> getAllBankAccounts(Long ngoId);

    void deleteBankAccount(Long ngoId,
                           Long accountId);

    // ==========================
    // Branch
    // ==========================

    BranchResponse createBranch(Long ngoId,
                                CreateBranchRequest request);

    BranchResponse updateBranch(Long ngoId,
                                Long branchId,
                                UpdateBranchRequest request);

    BranchResponse getBranch(Long ngoId,
                             Long branchId);

    List<BranchResponse> getAllBranches(Long ngoId);

    void deleteBranch(Long ngoId,
                      Long branchId);

    // ==========================
    // Complete Profile
    // ==========================

    CompleteNgoProfileResponse getCompleteProfile(Long ngoId);
}