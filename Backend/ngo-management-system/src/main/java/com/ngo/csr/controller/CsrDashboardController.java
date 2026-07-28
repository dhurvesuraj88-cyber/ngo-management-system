package com.ngo.csr.controller;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.csr.entity.CsrEmployeeVolunteer;
import com.ngo.csr.entity.CsrFund;
import com.ngo.csr.entity.CsrFundUtilization;
import com.ngo.csr.entity.CsrPartnerMaster;
import com.ngo.csr.entity.CsrProject;
import com.ngo.csr.service.CsrEmployeeVolunteerService;
import com.ngo.csr.service.CsrFundService;
import com.ngo.csr.service.CsrFundUtilizationService;
import com.ngo.csr.service.CsrPartnerService;
import com.ngo.csr.service.CsrProjectService;
import com.ngo.csr.service.CsrReportService;

@RestController
@RequestMapping("/api/csr/dashboard")
@CrossOrigin("*")
public class CsrDashboardController {

    private final CsrPartnerService partnerService;
    private final CsrProjectService projectService;
    private final CsrFundService fundService;
    private final CsrFundUtilizationService utilizationService;
    private final CsrEmployeeVolunteerService volunteerService;
    private final CsrReportService reportService;

    public CsrDashboardController(CsrPartnerService partnerService,
                                 CsrProjectService projectService,
                                 CsrFundService fundService,
                                 CsrFundUtilizationService utilizationService,
                                 CsrEmployeeVolunteerService volunteerService,
                                 CsrReportService reportService) {
        this.partnerService = partnerService;
        this.projectService = projectService;
        this.fundService = fundService;
        this.utilizationService = utilizationService;
        this.volunteerService = volunteerService;
        this.reportService = reportService;
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        List<CsrPartnerMaster> partners = partnerService.getAllPartners();
        List<CsrProject> projects = projectService.getAllProjects();
        List<CsrFund> funds = fundService.getAllFunds();
        List<CsrFundUtilization> utilizations = utilizationService.getAllUtilizations();
        List<CsrEmployeeVolunteer> volunteers = volunteerService.getAllVolunteers();

        BigDecimal totalSanctioned = projects.stream()
                .filter(p -> p.getSanctionedAmount() != null)
                .map(CsrProject::getSanctionedAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalReleased = funds.stream()
                .filter(f -> f.getAmountReceived() != null)
                .map(CsrFund::getAmountReceived)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalUtilized = utilizations.stream()
                .filter(u -> u.getUtilizedAmount() != null)
                .map(CsrFundUtilization::getUtilizedAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalHours = volunteers.stream()
                .filter(v -> v.getHoursContributed() != null)
                .map(CsrEmployeeVolunteer::getHoursContributed)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalPartners", partners.size());
        stats.put("totalProjects", projects.size());
        stats.put("totalFundsReceived", funds.size());
        stats.put("totalSanctionedAmount", totalSanctioned);
        stats.put("totalReleasedAmount", totalReleased);
        stats.put("totalUtilizedAmount", totalUtilized);
        stats.put("totalVolunteers", volunteers.size());
        stats.put("totalVolunteerHours", totalHours);

        return ResponseEntity.ok(stats);
    }
}
