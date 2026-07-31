package com.ngo.beneficiary.service;



import java.util.List;

import com.ngo.beneficiary.dto.request.BeneficiaryRegistrationRequest;
import com.ngo.beneficiary.dto.response.BeneficiaryRegistrationResponse;

public interface BeneficiaryRegistrationService {

    BeneficiaryRegistrationResponse createBeneficiaryRegistration(BeneficiaryRegistrationRequest request);

    BeneficiaryRegistrationResponse updateBeneficiaryRegistration(Long id, BeneficiaryRegistrationRequest request);

    BeneficiaryRegistrationResponse getBeneficiaryRegistrationById(Long id);

    List<BeneficiaryRegistrationResponse> getAllBeneficiaryRegistrations();

    void deleteBeneficiaryRegistration(Long id);
}
