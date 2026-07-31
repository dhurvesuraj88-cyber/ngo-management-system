package com.ngo.beneficiary.service;


import java.util.List;

import com.ngo.beneficiary.dto.request.SupportHistoryRequest;
import com.ngo.beneficiary.dto.response.SupportHistoryResponse;

public interface SupportHistoryService {

    SupportHistoryResponse createSupportHistory(SupportHistoryRequest request);

    SupportHistoryResponse updateSupportHistory(Long id, SupportHistoryRequest request);

    SupportHistoryResponse getSupportHistoryById(Long id);

    List<SupportHistoryResponse> getAllSupportHistories();

    java.util.List<SupportHistoryResponse> getSupportHistoriesByBeneficiaryId(Long beneficiaryId);

    void deleteSupportHistory(Long id);
}
