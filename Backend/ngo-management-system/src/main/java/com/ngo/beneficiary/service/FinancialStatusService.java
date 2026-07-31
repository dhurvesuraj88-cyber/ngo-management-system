package com.ngo.beneficiary.service;


import java.util.List;

import com.ngo.beneficiary.dto.request.FinancialStatusRequest;
import com.ngo.beneficiary.dto.response.FinancialStatusResponse;

public interface FinancialStatusService {

    FinancialStatusResponse createFinancialStatus(FinancialStatusRequest request);

    FinancialStatusResponse updateFinancialStatus(Long id, FinancialStatusRequest request);

    FinancialStatusResponse getFinancialStatusById(Long id);

    List<FinancialStatusResponse> getAllFinancialStatuss();

    java.util.List<FinancialStatusResponse> getFinancialStatussByBeneficiaryId(Long beneficiaryId);

    void deleteFinancialStatus(Long id);
}
