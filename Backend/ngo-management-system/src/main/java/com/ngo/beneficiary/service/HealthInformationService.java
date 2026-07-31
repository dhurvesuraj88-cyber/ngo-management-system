package com.ngo.beneficiary.service;


import java.util.List;

import com.ngo.beneficiary.dto.request.HealthInformationRequest;
import com.ngo.beneficiary.dto.response.HealthInformationResponse;

public interface HealthInformationService {

    HealthInformationResponse createHealthInformation(HealthInformationRequest request);

    HealthInformationResponse updateHealthInformation(Long id, HealthInformationRequest request);

    HealthInformationResponse getHealthInformationById(Long id);

    List<HealthInformationResponse> getAllHealthInformations();

    java.util.List<HealthInformationResponse> getHealthInformationsByBeneficiaryId(Long beneficiaryId);

    void deleteHealthInformation(Long id);
}
