package com.ngo.csr.service;

import java.util.List;

import com.ngo.csr.entity.CsrFund;

public interface CsrFundService {
    CsrFund recordFund(CsrFund fund);
    List<CsrFund> getAllFunds();
    CsrFund getFundById(Long id);
    List<CsrFund> getFundsByProjectId(Long projectId);
    List<CsrFund> getFundsByPartnerId(Long partnerId);
    CsrFund updateFund(Long id, CsrFund fund);
    void deleteFund(Long id);
}
