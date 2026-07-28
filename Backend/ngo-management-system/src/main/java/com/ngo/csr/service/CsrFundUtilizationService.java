package com.ngo.csr.service;

import java.util.List;

import com.ngo.csr.entity.CsrFundUtilization;

public interface CsrFundUtilizationService {
    CsrFundUtilization recordUtilization(CsrFundUtilization utilization);
    List<CsrFundUtilization> getAllUtilizations();
    CsrFundUtilization getUtilizationById(Long id);
    List<CsrFundUtilization> getUtilizationsByProjectId(Long projectId);
    CsrFundUtilization updateUtilization(Long id, CsrFundUtilization utilization);
    void deleteUtilization(Long id);
}
