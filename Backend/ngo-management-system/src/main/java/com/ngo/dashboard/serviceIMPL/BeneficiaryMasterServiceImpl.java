package com.ngo.dashboard.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.dashboard.entity.BeneficiaryMaster;
import com.ngo.dashboard.repository.BeneficiaryMasterRepository;
import com.ngo.dashboard.service.BeneficiaryMasterService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BeneficiaryMasterServiceImpl implements BeneficiaryMasterService {

    private final BeneficiaryMasterRepository repository;

    @Override
    public BeneficiaryMaster saveBeneficiary(BeneficiaryMaster beneficiary) {

        if (repository.existsByBeneficiaryCode(beneficiary.getBeneficiaryCode())) {
            throw new RuntimeException("Beneficiary Code already exists.");
        }

        return repository.save(beneficiary);
    }

    @Override
    public List<BeneficiaryMaster> getAllBeneficiaries() {
        return repository.findAll();
    }

    @Override
    public BeneficiaryMaster getBeneficiaryById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found with id : " + id));
    }

    @Override
    public BeneficiaryMaster updateBeneficiary(Long id, BeneficiaryMaster beneficiary) {

        BeneficiaryMaster existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found with id : " + id));

        existing.setBeneficiaryCode(beneficiary.getBeneficiaryCode());
        existing.setFullName(beneficiary.getFullName());
        existing.setGender(beneficiary.getGender());
        existing.setDob(beneficiary.getDob());
        existing.setMobile(beneficiary.getMobile());
        existing.setAddress(beneficiary.getAddress());
        existing.setProjectId(beneficiary.getProjectId());
        existing.setStatus(beneficiary.getStatus());

        return repository.save(existing);
    }

    @Override
    public void deleteBeneficiary(Long id) {

        BeneficiaryMaster existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found with id : " + id));

        repository.delete(existing);
    }
}