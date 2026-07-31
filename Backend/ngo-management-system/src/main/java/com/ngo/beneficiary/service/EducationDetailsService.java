package com.ngo.beneficiary.service;


import java.util.List;

import com.ngo.beneficiary.dto.request.EducationDetailsRequest;
import com.ngo.beneficiary.dto.response.EducationDetailsResponse;

public interface EducationDetailsService {

    EducationDetailsResponse createEducationDetails(EducationDetailsRequest request);

    EducationDetailsResponse updateEducationDetails(Long id, EducationDetailsRequest request);

    EducationDetailsResponse getEducationDetailsById(Long id);

    List<EducationDetailsResponse> getAllEducationDetailss();

    java.util.List<EducationDetailsResponse> getEducationDetailssByBeneficiaryId(Long beneficiaryId);

    void deleteEducationDetails(Long id);
}
