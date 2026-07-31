package com.ngo.csr.service;

import java.util.List;

import com.ngo.csr.controller.CsrReport;

public interface CsrReportService {
    CsrReport createReport(CsrReport report);
    List<CsrReport> getAllReports();
    CsrReport getReportById(Long id);
    List<CsrReport> getReportsByProjectId(Long projectId);
    CsrReport updateReport(Long id, CsrReport report);
    void deleteReport(Long id);
}
