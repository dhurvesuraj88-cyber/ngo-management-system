package com.ngo.profile.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
import com.ngo.profile.entity.Ngo;
import com.ngo.profile.entity.NgoBankAccount;
import com.ngo.profile.entity.NgoBranch;
import com.ngo.profile.entity.NgoFcra;
import com.ngo.profile.entity.NgoRegistration;
import com.ngo.profile.entity.NgoTaxDetails;
import com.ngo.profile.entity.NgoTaxExemption;
import com.ngo.profile.exception.DuplicateResourceException;
import com.ngo.profile.exception.ResourceNotFoundException;
import com.ngo.profile.mapper.BankAccountMapper;
import com.ngo.profile.mapper.BranchMapper;
import com.ngo.profile.mapper.FcraMapper;
import com.ngo.profile.mapper.NgoMapper;
import com.ngo.profile.mapper.RegistrationMapper;
import com.ngo.profile.mapper.TaxDetailsMapper;
import com.ngo.profile.mapper.TaxExemptionMapper;
import com.ngo.profile.repository.NgoBankAccountRepository;
import com.ngo.profile.repository.NgoBranchRepository;
import com.ngo.profile.repository.NgoFcraRepository;
import com.ngo.profile.repository.NgoRegistrationRepository;
import com.ngo.profile.repository.NgoRepository;
import com.ngo.profile.repository.NgoTaxDetailsRepository;
import com.ngo.profile.repository.NgoTaxExemptionRepository;
import com.ngo.profile.service.NgoProfileService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class NgoProfileServiceImpl implements NgoProfileService {

    // ============================
    // Repositories
    // ============================

    private final NgoRepository ngoRepository;
    private final NgoRegistrationRepository registrationRepository;
    private final NgoTaxDetailsRepository taxDetailsRepository;
    private final NgoTaxExemptionRepository taxExemptionRepository;
    private final NgoFcraRepository fcraRepository;
    private final NgoBankAccountRepository bankAccountRepository;
    private final NgoBranchRepository branchRepository;

    // ============================
    // Mappers
    // ============================

    private final NgoMapper ngoMapper;
    private final RegistrationMapper registrationMapper;
    private final TaxDetailsMapper taxDetailsMapper;
    private final TaxExemptionMapper taxExemptionMapper;
    private final FcraMapper fcraMapper;
    private final BankAccountMapper bankAccountMapper;
    private final BranchMapper branchMapper;

    // ============================================================
    // PRIVATE HELPER
    // ============================================================

    private Ngo getNgoEntity(Long ngoId) {

        Ngo ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new ResourceNotFoundException("NGO not found."));

        if (ngo.isDeleted()) {
            throw new ResourceNotFoundException("NGO not found.");
        }

        return ngo;
    }
    private NgoBankAccount getBankAccountEntity(Long ngoId, Long accountId) {

        return bankAccountRepository.findByNgoIdAndId(ngoId, accountId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Bank Account not found."));
    }
    private NgoBranch getBranchEntity(Long ngoId, Long branchId) {

    	return branchRepository
    	        .findByIdAndDeletedFalse(branchId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Branch not found."));
    }

    // ============================================================
    // NGO CRUD
    // ============================================================

    @Override
    public NgoResponse createNgo(CreateNgoRequest request) {

        if (ngoRepository.existsByNgoCode(request.getNgoCode())) {
            throw new DuplicateResourceException("NGO Code already exists.");
        }

        if (ngoRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists.");
        }

        Ngo ngo = ngoMapper.toEntity(request);

        ngo = ngoRepository.save(ngo);

        return ngoMapper.toResponse(ngo);
    }

    @Override
    public NgoResponse updateNgo(Long ngoId, UpdateNgoRequest request) {

        Ngo ngo = getNgoEntity(ngoId);

        if (request.getNgoCode() != null
                && !request.getNgoCode().equals(ngo.getNgoCode())
                && ngoRepository.existsByNgoCode(request.getNgoCode())) {

            throw new DuplicateResourceException("NGO Code already exists.");
        }

        if (request.getEmail() != null
                && !request.getEmail().equals(ngo.getEmail())
                && ngoRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException("Email already exists.");
        }

        ngoMapper.updateEntity(request, ngo);

        ngo = ngoRepository.save(ngo);

        return ngoMapper.toResponse(ngo);
    }

    @Override
    @Transactional(readOnly = true)
    public NgoResponse getNgo(Long ngoId) {

        return ngoMapper.toResponse(getNgoEntity(ngoId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NgoResponse> getAllNgos() {

        return ngoRepository.findByDeletedFalse()
                .stream()
                .map(ngoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteNgo(Long ngoId) {

        Ngo ngo = getNgoEntity(ngoId);

        ngo.setDeleted(true);

        ngoRepository.save(ngo);
    }
    
    @Override
    public RegistrationResponse createRegistration(Long ngoId, CreateRegistrationRequest request) {

        Ngo ngo = getNgoEntity(ngoId);

        if (registrationRepository.findByNgoId(ngoId).isPresent()) {
            throw new DuplicateResourceException("Registration already exists for this NGO.");
        }

        if (registrationRepository.existsByRegistrationNumber(request.getRegistrationNumber())) {
            throw new DuplicateResourceException("Registration number already exists.");
        }

        NgoRegistration registration = registrationMapper.toEntity(request);

        registration.setNgo(ngo);

        registration = registrationRepository.save(registration);

        return registrationMapper.toResponse(registration);
    }
    
    @Override
    public RegistrationResponse updateRegistration(Long ngoId,
                                                   UpdateRegistrationRequest request) {

        getNgoEntity(ngoId);

        NgoRegistration registration = registrationRepository.findByNgoId(ngoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Registration not found."));

        if (request.getRegistrationNumber() != null
                && !request.getRegistrationNumber()
                        .equals(registration.getRegistrationNumber())
                && registrationRepository.existsByRegistrationNumber(
                        request.getRegistrationNumber())) {

            throw new DuplicateResourceException(
                    "Registration number already exists.");
        }

        registrationMapper.updateEntity(request, registration);

        registration = registrationRepository.save(registration);

        return registrationMapper.toResponse(registration);
    } 

    
    @Override
    @Transactional(readOnly = true)
    public RegistrationResponse getRegistration(Long ngoId) {

        getNgoEntity(ngoId);

        NgoRegistration registration = registrationRepository.findByNgoId(ngoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Registration not found."));

        return registrationMapper.toResponse(registration);
    }
    @Override
    public TaxDetailsResponse createTaxDetails(Long ngoId,
                                               CreateTaxDetailsRequest request) {

        Ngo ngo = getNgoEntity(ngoId);

        if (taxDetailsRepository.findByNgoId(ngoId).isPresent()) {
            throw new DuplicateResourceException(
                    "Tax Details already exist for this NGO.");
        }

        if (taxDetailsRepository.existsByPanNumber(request.getPanNumber())) {
            throw new DuplicateResourceException(
                    "PAN Number already exists.");
        }

        if (Boolean.TRUE.equals(request.getGstAvailable())
                && request.getGstNumber() != null
                && taxDetailsRepository.existsByGstNumber(request.getGstNumber())) {

            throw new DuplicateResourceException(
                    "GST Number already exists.");
        }

        NgoTaxDetails taxDetails = taxDetailsMapper.toEntity(request);

        taxDetails.setNgo(ngo);

        taxDetails = taxDetailsRepository.save(taxDetails);

        return taxDetailsMapper.toResponse(taxDetails);
    }
    
    @Override
    public TaxDetailsResponse updateTaxDetails(Long ngoId,
                                               UpdateTaxDetailsRequest request) {

        getNgoEntity(ngoId);

        NgoTaxDetails taxDetails = taxDetailsRepository.findByNgoId(ngoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tax Details not found."));

        if (request.getPanNumber() != null
                && !request.getPanNumber().equals(taxDetails.getPanNumber())
                && taxDetailsRepository.existsByPanNumber(request.getPanNumber())) {

            throw new DuplicateResourceException(
                    "PAN Number already exists.");
        }

        if (Boolean.TRUE.equals(request.getGstAvailable())
                && request.getGstNumber() != null
                && !request.getGstNumber().equals(taxDetails.getGstNumber())
                && taxDetailsRepository.existsByGstNumber(request.getGstNumber())) {

            throw new DuplicateResourceException(
                    "GST Number already exists.");
        }

        taxDetailsMapper.updateEntity(request, taxDetails);

        taxDetails = taxDetailsRepository.save(taxDetails);

        return taxDetailsMapper.toResponse(taxDetails);
    }
    
    @Override
    @Transactional(readOnly = true)
    public TaxDetailsResponse getTaxDetails(Long ngoId) {

        getNgoEntity(ngoId);

        NgoTaxDetails taxDetails = taxDetailsRepository.findByNgoId(ngoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tax Details not found."));

        return taxDetailsMapper.toResponse(taxDetails);
    }
    @Override
    public TaxExemptionResponse createTaxExemption(Long ngoId,
                                                   CreateTaxExemptionRequest request) {

        Ngo ngo = getNgoEntity(ngoId);

        if (taxExemptionRepository.findByNgoId(ngoId).isPresent()) {
            throw new DuplicateResourceException(
                    "Tax Exemption already exists for this NGO.");
        }

        if (request.getRegistration12A() != null
                && taxExemptionRepository.existsByRegistration12A(
                        request.getRegistration12A())) {

            throw new DuplicateResourceException(
                    "12A Registration already exists.");
        }

        if (request.getRegistration80G() != null
                && taxExemptionRepository.existsByRegistration80G(
                        request.getRegistration80G())) {

            throw new DuplicateResourceException(
                    "80G Registration already exists.");
        }

        NgoTaxExemption taxExemption = taxExemptionMapper.toEntity(request);

        taxExemption.setNgo(ngo);

        taxExemption = taxExemptionRepository.save(taxExemption);

        return taxExemptionMapper.toResponse(taxExemption);
    }
    @Override
    public TaxExemptionResponse updateTaxExemption(
            Long ngoId,
            UpdateTaxExemptionRequest request) {

        getNgoEntity(ngoId);

        NgoTaxExemption taxExemption = taxExemptionRepository.findByNgoId(ngoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tax Exemption not found."));

        if (request.getRegistration12A() != null
                && !request.getRegistration12A()
                        .equals(taxExemption.getRegistration12A())
                && taxExemptionRepository.existsByRegistration12A(
                        request.getRegistration12A())) {

            throw new DuplicateResourceException(
                    "12A Registration already exists.");
        }

        if (request.getRegistration80G() != null
                && !request.getRegistration80G()
                        .equals(taxExemption.getRegistration80G())
                && taxExemptionRepository.existsByRegistration80G(
                        request.getRegistration80G())) {

            throw new DuplicateResourceException(
                    "80G Registration already exists.");
        }

        taxExemptionMapper.updateEntity(request, taxExemption);

        taxExemption = taxExemptionRepository.save(taxExemption);

        return taxExemptionMapper.toResponse(taxExemption);
    }
    @Override
    @Transactional(readOnly = true)
    public TaxExemptionResponse getTaxExemption(Long ngoId) {

        getNgoEntity(ngoId);

        NgoTaxExemption taxExemption = taxExemptionRepository.findByNgoId(ngoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tax Exemption not found."));

        return taxExemptionMapper.toResponse(taxExemption);
    }
    
    @Override
    public FcraResponse createFcra(Long ngoId, CreateFcraRequest request) {

        Ngo ngo = getNgoEntity(ngoId);

        if (fcraRepository.findByNgoId(ngoId).isPresent()) {
            throw new DuplicateResourceException(
                    "FCRA details already exist for this NGO.");
        }

        if (Boolean.TRUE.equals(request.getHasFcra())
                && request.getFcraNumber() != null
                && fcraRepository.existsByFcraNumber(request.getFcraNumber())) {

            throw new DuplicateResourceException(
                    "FCRA Number already exists.");
        }

        NgoFcra fcra = fcraMapper.toEntity(request);

        fcra.setNgo(ngo);

        fcra = fcraRepository.save(fcra);

        return fcraMapper.toResponse(fcra);
    }
    
    @Override
    public FcraResponse updateFcra(Long ngoId,
                                   UpdateFcraRequest request) {

        getNgoEntity(ngoId);

        NgoFcra fcra = fcraRepository.findByNgoId(ngoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "FCRA details not found."));

        if (Boolean.TRUE.equals(request.getHasFcra())
                && request.getFcraNumber() != null
                && !request.getFcraNumber().equals(fcra.getFcraNumber())
                && fcraRepository.existsByFcraNumber(request.getFcraNumber())) {

            throw new DuplicateResourceException(
                    "FCRA Number already exists.");
        }

        fcraMapper.updateEntity(request, fcra);

        fcra = fcraRepository.save(fcra);

        return fcraMapper.toResponse(fcra);
    }
    @Override
    @Transactional(readOnly = true)
    public FcraResponse getFcra(Long ngoId) {

        getNgoEntity(ngoId);

        NgoFcra fcra = fcraRepository.findByNgoId(ngoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "FCRA details not found."));

        return fcraMapper.toResponse(fcra);
    }
    @Override
    public BankAccountResponse createBankAccount(Long ngoId,
                                                 CreateBankAccountRequest request) {

        Ngo ngo = getNgoEntity(ngoId);

        if (bankAccountRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new DuplicateResourceException(
                    "Account number already exists.");
        }

        if (request.isPrimaryAccount()) { 

            bankAccountRepository.findByNgoIdAndPrimaryAccountTrue(ngoId)
                    .ifPresent(account -> {
                        account.setPrimaryAccount(false);
                        bankAccountRepository.save(account);
                    });
        }

        NgoBankAccount account = bankAccountMapper.toEntity(request);

        account.setNgo(ngo);

        account = bankAccountRepository.save(account);

        return bankAccountMapper.toResponse(account);
    }
    @Override
    public BankAccountResponse updateBankAccount(Long ngoId,
                                                 Long accountId,
                                                 UpdateBankAccountRequest request) {

        getNgoEntity(ngoId);

        NgoBankAccount account = getBankAccountEntity(ngoId, accountId);

        if (request.getAccountNumber() != null
                && !request.getAccountNumber().equals(account.getAccountNumber())
                && bankAccountRepository.existsByAccountNumber(request.getAccountNumber())) {

            throw new DuplicateResourceException(
                    "Account number already exists.");
        }

        if (request.isPrimaryAccount()) {

            bankAccountRepository.findByNgoIdAndPrimaryAccountTrue(ngoId)
                    .ifPresent(primary -> {

                        if (!primary.getId().equals(accountId)) {
                            primary.setPrimaryAccount(false);
                            bankAccountRepository.save(primary);
                        }
                    });
        }

        bankAccountMapper.updateEntity(request, account);

        account = bankAccountRepository.save(account);

        return bankAccountMapper.toResponse(account);
    }
    
    @Override
    @Transactional(readOnly = true)
    public BankAccountResponse getBankAccount(Long ngoId, Long accountId) {

        getNgoEntity(ngoId);

        NgoBankAccount account = getBankAccountEntity(ngoId, accountId);

        return bankAccountMapper.toResponse(account);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<BankAccountResponse> getAllBankAccounts(Long ngoId) {

        getNgoEntity(ngoId);

        return bankAccountRepository.findByNgoId(ngoId)
                .stream()
                .map(bankAccountMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteBankAccount(Long ngoId, Long accountId) {

        getNgoEntity(ngoId);

        NgoBankAccount account = getBankAccountEntity(ngoId, accountId);

        account.setDeleted(true);

        bankAccountRepository.save(account);
    }
    
    @Override
    public BranchResponse createBranch(Long ngoId,
                                       CreateBranchRequest request) {

        Ngo ngo = getNgoEntity(ngoId);

        if (branchRepository.existsByBranchCode(request.getBranchCode())) {
            throw new DuplicateResourceException(
                    "Branch code already exists.");
        }

        NgoBranch branch = branchMapper.toEntity(request);

        branch.setNgo(ngo);

        branch = branchRepository.save(branch);

        return branchMapper.toResponse(branch);
    }
    
    @Override
    public BranchResponse updateBranch(Long ngoId,
                                       Long branchId,
                                       UpdateBranchRequest request) {

        getNgoEntity(ngoId);

        NgoBranch branch = getBranchEntity(ngoId, branchId);

        if (!branch.getBranchCode().equals(request.getBranchCode())
                && branchRepository.existsByBranchCode(request.getBranchCode())) {

            throw new DuplicateResourceException("Branch code already exists.");
        }

        branchMapper.updateEntity(request, branch);

        branch = branchRepository.save(branch);

        return branchMapper.toResponse(branch);
    }
    
    @Override
    @Transactional(readOnly = true)
    public BranchResponse getBranch(Long ngoId, Long branchId) {

        getNgoEntity(ngoId);

        NgoBranch branch = getBranchEntity(ngoId, branchId);

        return branchMapper.toResponse(branch);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<BranchResponse> getAllBranches(Long ngoId) {

        getNgoEntity(ngoId);

        return branchRepository.findByNgoIdAndDeletedFalse(ngoId)
                .stream()
                .map(branchMapper::toResponse)
                .toList();
    }
    
    @Override
    public void deleteBranch(Long ngoId, Long branchId) {

        getNgoEntity(ngoId);

        NgoBranch branch = getBranchEntity(ngoId, branchId);

        branch.setDeleted(true);

        branchRepository.save(branch);
    }
    @Override
    @Transactional(readOnly = true)
    public CompleteNgoProfileResponse getCompleteProfile(Long ngoId) {

        Ngo ngo = getNgoEntity(ngoId);

        return CompleteNgoProfileResponse.builder()
                .ngo(ngoMapper.toResponse(ngo))

                .registration(
                        ngo.getRegistration() != null
                                ? registrationMapper.toResponse(ngo.getRegistration())
                                : null)

                .taxDetails(
                        ngo.getTaxDetails() != null
                                ? taxDetailsMapper.toResponse(ngo.getTaxDetails())
                                : null)

                .taxExemption(
                        ngo.getTaxExemption() != null
                                ? taxExemptionMapper.toResponse(ngo.getTaxExemption())
                                : null)

                .fcra(
                        ngo.getFcra() != null
                                ? fcraMapper.toResponse(ngo.getFcra())
                                : null)

                .bankAccounts(
                        ngo.getBankAccounts()
                                .stream()
                                .filter(account -> !account.isDeleted())
                                .map(bankAccountMapper::toResponse)
                                .toList())

                .branches(
                        ngo.getBranches()
                                .stream()
                                .filter(branch -> !branch.isDeleted())
                                .map(branchMapper::toResponse)
                                .toList())

                .build();
    }
}