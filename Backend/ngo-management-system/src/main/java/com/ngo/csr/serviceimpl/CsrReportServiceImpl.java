package com.ngo.csr.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.csr.controller.CsrReport;
import com.ngo.csr.repository.CsrReportRepository;
import com.ngo.csr.service.CsrReportService;

@Service
public class CsrReportServiceImpl implements CsrReportService {

    private final CsrReportRepository repository;

    public CsrReportServiceImpl(CsrReportRepository repository) {
        this.repository = repository;
    }

    @Override
    public CsrReport createReport(CsrReport report) {
        return repository.save(report);
    }

    @Override
    public List<CsrReport> getAllReports() {
        return repository.findAll();
    }

    @Override
    public CsrReport getReportById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CSR Report not found with id: " + id));
    }

    @Override
    public List<CsrReport> getReportsByProjectId(Long projectId) {
        return repository.findByCsrProject_CsrProjectId(projectId);
    }

    @Override
    public CsrReport updateReport(Long id, CsrReport report) {
        CsrReport existing = getReportById(id);
        existing.setReportType(report.getReportType());
        existing.setReportTitle(report.getReportTitle());
        existing.setReportDate(report.getReportDate());
        existing.setBeneficiariesServed(report.getBeneficiariesServed());
        existing.setTotalFundReceived(report.getTotalFundReceived());
        existing.setTotalFundUtilized(report.getTotalFundUtilized());
        existing.setProjectProgress(report.getProjectProgress());
        existing.setAchievements(report.getAchievements());
        existing.setChallenges(report.getChallenges());
        existing.setRecommendations(report.getRecommendations());
        existing.setReportFile(report.getReportFile());
        existing.setPreparedBy(report.getPreparedBy());
        existing.setApprovedBy(report.getApprovedBy());
        existing.setApprovalStatus(report.getApprovalStatus());
        if (report.getCsrProject() != null) {
            existing.setCsrProject(report.getCsrProject());
        }
        return repository.save(existing);
    }

    @Override
    public void deleteReport(Long id) {
        repository.deleteById(id);
    }
}
