package com.ngo.beneficiary.service;


import java.util.List;

import com.ngo.beneficiary.dto.request.CaseHistoryRequest;
import com.ngo.beneficiary.dto.response.CaseHistoryResponse;

public interface CaseHistoryService {

    CaseHistoryResponse createCaseHistory(CaseHistoryRequest request);

    CaseHistoryResponse updateCaseHistory(Long id, CaseHistoryRequest request);

    CaseHistoryResponse getCaseHistoryById(Long id);

    List<CaseHistoryResponse> getAllCaseHistories();

    java.util.List<CaseHistoryResponse> getCaseHistoriesByBeneficiaryId(Long beneficiaryId);

    void deleteCaseHistory(Long id);
}
