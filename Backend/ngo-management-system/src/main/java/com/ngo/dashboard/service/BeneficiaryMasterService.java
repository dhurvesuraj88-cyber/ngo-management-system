package com.ngo.dashboard.service;

import java.util.List;

import com.ngo.dashboard.entity.BeneficiaryMaster;

public interface BeneficiaryMasterService {

    BeneficiaryMaster saveBeneficiary(BeneficiaryMaster beneficiary);

    List<BeneficiaryMaster> getAllBeneficiaries();

    BeneficiaryMaster getBeneficiaryById(Long id);

    BeneficiaryMaster updateBeneficiary(Long id, BeneficiaryMaster beneficiary);

    void deleteBeneficiary(Long id);
}