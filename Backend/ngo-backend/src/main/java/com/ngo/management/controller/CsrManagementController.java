package com.ngo.management.controller;

import com.ngo.management.model.*;
import com.ngo.management.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/csr")
@CrossOrigin(origins = "*")
public class CsrManagementController {

    private final CsrCorporatePartnerRepository partnerRepo;
    private final CsrReportRepository reportRepo;
    private final CsrProjectRepository projectRepo;
    private final CsrFundUtilizationRepository utilizationRepo;
    private final CsrEmployeeVolunteerRepository volunteerRepo;

    public CsrManagementController(
            CsrCorporatePartnerRepository partnerRepo,
            CsrReportRepository reportRepo,
            CsrProjectRepository projectRepo,
            CsrFundUtilizationRepository utilizationRepo,
            CsrEmployeeVolunteerRepository volunteerRepo) {
        this.partnerRepo = partnerRepo;
        this.reportRepo = reportRepo;
        this.projectRepo = projectRepo;
        this.utilizationRepo = utilizationRepo;
        this.volunteerRepo = volunteerRepo;
    }

    // 1. CORPORATE PARTNERS ENDPOINTS
    @GetMapping("/corporate-partners")
    public List<CsrCorporatePartner> getCorporatePartners() {
        return partnerRepo.findAll();
    }

    @PostMapping("/corporate-partners")
    public CsrCorporatePartner createCorporatePartner(@RequestBody CsrCorporatePartner partner) {
        return partnerRepo.save(partner);
    }

    @PutMapping("/corporate-partners/{id}")
    public ResponseEntity<CsrCorporatePartner> updateCorporatePartner(@PathVariable Long id, @RequestBody CsrCorporatePartner details) {
        return partnerRepo.findById(id).map(p -> {
            p.setCompanyName(details.getCompanyName());
            p.setCinNumber(details.getCinNumber());
            p.setFocusArea(details.getFocusArea());
            p.setCommittedBudget(details.getCommittedBudget());
            p.setMouSignDate(details.getMouSignDate());
            p.setContactPerson(details.getContactPerson());
            p.setEmail(details.getEmail());
            p.setPhone(details.getPhone());
            p.setStatus(details.getStatus());
            return ResponseEntity.ok(partnerRepo.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/corporate-partners/{id}")
    public ResponseEntity<Void> deleteCorporatePartner(@PathVariable Long id) {
        partnerRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 2. CSR REPORTS ENDPOINTS
    @GetMapping("/reports")
    public List<CsrReport> getReports() {
        return reportRepo.findAll();
    }

    @PostMapping("/reports")
    public CsrReport createReport(@RequestBody CsrReport report) {
        return reportRepo.save(report);
    }

    @PutMapping("/reports/{id}")
    public ResponseEntity<CsrReport> updateReport(@PathVariable Long id, @RequestBody CsrReport details) {
        return reportRepo.findById(id).map(r -> {
            r.setReportTitle(details.getReportTitle());
            r.setReportType(details.getReportType());
            r.setFinancialYear(details.getFinancialYear());
            r.setCorporatePartner(details.getCorporatePartner());
            r.setSubmissionDate(details.getSubmissionDate());
            r.setAuditedBy(details.getAuditedBy());
            r.setStatus(details.getStatus());
            return ResponseEntity.ok(reportRepo.save(r));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/reports/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        reportRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 3. CSR PROJECTS ENDPOINTS
    @GetMapping("/projects")
    public List<CsrProject> getProjects() {
        return projectRepo.findAll();
    }

    @PostMapping("/projects")
    public CsrProject createProject(@RequestBody CsrProject project) {
        return projectRepo.save(project);
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<CsrProject> updateProject(@PathVariable Long id, @RequestBody CsrProject details) {
        return projectRepo.findById(id).map(p -> {
            p.setProjectName(details.getProjectName());
            p.setCorporatePartner(details.getCorporatePartner());
            p.setLocation(details.getLocation());
            p.setSanctionedBudget(details.getSanctionedBudget());
            p.setDisbursedAmount(details.getDisbursedAmount());
            p.setTargetBeneficiaries(details.getTargetBeneficiaries());
            p.setReachedBeneficiaries(details.getReachedBeneficiaries());
            p.setStartDate(details.getStartDate());
            p.setEndDate(details.getEndDate());
            p.setStatus(details.getStatus());
            return ResponseEntity.ok(projectRepo.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        projectRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 4. FUND UTILIZATION ENDPOINTS
    @GetMapping("/fund-utilization")
    public List<CsrFundUtilization> getFundUtilization() {
        return utilizationRepo.findAll();
    }

    @PostMapping("/fund-utilization")
    public CsrFundUtilization createFundUtilization(@RequestBody CsrFundUtilization utilization) {
        return utilizationRepo.save(utilization);
    }

    @PutMapping("/fund-utilization/{id}")
    public ResponseEntity<CsrFundUtilization> updateFundUtilization(@PathVariable Long id, @RequestBody CsrFundUtilization details) {
        return utilizationRepo.findById(id).map(u -> {
            u.setVoucherNumber(details.getVoucherNumber());
            u.setCorporatePartner(details.getCorporatePartner());
            u.setCsrProject(details.getCsrProject());
            u.setExpenseCategory(details.getExpenseCategory());
            u.setAmountSpent(details.getAmountSpent());
            u.setTransactionDate(details.getTransactionDate());
            u.setInvoiceNumber(details.getInvoiceNumber());
            u.setStatus(details.getStatus());
            return ResponseEntity.ok(utilizationRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/fund-utilization/{id}")
    public ResponseEntity<Void> deleteFundUtilization(@PathVariable Long id) {
        utilizationRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 5. EMPLOYEE VOLUNTEERING ENDPOINTS
    @GetMapping("/employee-volunteering")
    public List<CsrEmployeeVolunteer> getEmployeeVolunteering() {
        return volunteerRepo.findAll();
    }

    @PostMapping("/employee-volunteering")
    public CsrEmployeeVolunteer createEmployeeVolunteer(@RequestBody CsrEmployeeVolunteer volunteer) {
        return volunteerRepo.save(volunteer);
    }

    @PutMapping("/employee-volunteering/{id}")
    public ResponseEntity<CsrEmployeeVolunteer> updateEmployeeVolunteer(@PathVariable Long id, @RequestBody CsrEmployeeVolunteer details) {
        return volunteerRepo.findById(id).map(v -> {
            v.setDriveName(details.getDriveName());
            v.setCorporatePartner(details.getCorporatePartner());
            v.setVolunteerCount(details.getVolunteerCount());
            v.setTotalHours(details.getTotalHours());
            v.setActivityType(details.getActivityType());
            v.setLocation(details.getLocation());
            v.setDriveDate(details.getDriveDate());
            v.setStatus(details.getStatus());
            return ResponseEntity.ok(volunteerRepo.save(v));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/employee-volunteering/{id}")
    public ResponseEntity<Void> deleteEmployeeVolunteer(@PathVariable Long id) {
        volunteerRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
