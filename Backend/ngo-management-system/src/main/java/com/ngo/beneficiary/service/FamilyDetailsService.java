package com.ngo.beneficiary.service;


import java.util.List;

import com.ngo.beneficiary.dto.request.FamilyDetailsRequest;
import com.ngo.beneficiary.dto.response.FamilyDetailsResponse;

public interface FamilyDetailsService {

    FamilyDetailsResponse createFamilyDetails(FamilyDetailsRequest request);

    FamilyDetailsResponse updateFamilyDetails(Long id, FamilyDetailsRequest request);

    FamilyDetailsResponse getFamilyDetailsById(Long id);

    List<FamilyDetailsResponse> getAllFamilyDetailss();

    java.util.List<FamilyDetailsResponse> getFamilyDetailssByBeneficiaryId(Long beneficiaryId);

    void deleteFamilyDetails(Long id);
}
