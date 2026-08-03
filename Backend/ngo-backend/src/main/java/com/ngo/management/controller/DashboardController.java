package com.ngo.management.controller;

import com.ngo.management.repository.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final DonationRepository donationRepo;
    private final ProjectRepository projectRepo;
    private final BeneficiaryRepository beneficiaryRepo;
    private final VolunteerRepository volunteerRepo;
    private final FinanceRecordRepository financeRepo;

    public DashboardController(
            DonationRepository donationRepo,
            ProjectRepository projectRepo,
            BeneficiaryRepository beneficiaryRepo,
            VolunteerRepository volunteerRepo,
            FinanceRecordRepository financeRepo) {
        this.donationRepo = donationRepo;
        this.projectRepo = projectRepo;
        this.beneficiaryRepo = beneficiaryRepo;
        this.volunteerRepo = volunteerRepo;
        this.financeRepo = financeRepo;
    }

    @GetMapping("/summary")
    public Map<String, Object> getDashboardSummary() {
        Map<String, Object> summary = new HashMap<>();

        double totalDonations = donationRepo.findAll().stream().mapToDouble(d -> d.getAmount() != null ? d.getAmount() : 0.0).sum();
        long activeProjects = projectRepo.findAll().stream().filter(p -> "In Progress".equalsIgnoreCase(p.getStatus())).count();
        long totalBeneficiaries = beneficiaryRepo.count();
        long activeVolunteers = volunteerRepo.findAll().stream().filter(v -> "Active".equalsIgnoreCase(v.getStatus())).count();

        summary.put("totalDonations", totalDonations);
        summary.put("activeProjects", activeProjects);
        summary.put("totalBeneficiaries", totalBeneficiaries);
        summary.put("activeVolunteers", activeVolunteers);

        // Chart Data (Monthly Income & Expense)
        List<Map<String, Object>> monthlyCharts = Arrays.asList(
            Map.of("month", "Jan", "income", 420000, "expense", 280000),
            Map.of("month", "Feb", "income", 380000, "expense", 310000),
            Map.of("month", "Mar", "income", 510000, "expense", 410000),
            Map.of("month", "Apr", "income", 460000, "expense", 350000),
            Map.of("month", "May", "income", 600000, "expense", 490000),
            Map.of("month", "Jun", "income", 780000, "expense", 520000),
            Map.of("month", "Jul", "income", 850000, "expense", 610000)
        );
        summary.put("monthlyCharts", monthlyCharts);

        // Pending Approvals
        List<Map<String, String>> pendingApprovals = Arrays.asList(
            Map.of("id", "101", "title", "80G Tax Exemption Certificate Request", "requester", "Rajesh Kumar", "type", "Tax Certificate", "date", "2026-07-29"),
            Map.of("id", "102", "title", "Voucher #VOUCH-1004 Expense Approval (₹45,000)", "requester", "Karan Malhotra", "type", "Finance Voucher", "date", "2026-07-30"),
            Map.of("id", "103", "title", "New Volunteer Registration - Skills Verification", "requester", "Sneha Patel", "type", "Volunteer", "date", "2026-07-31")
        );
        summary.put("pendingApprovals", pendingApprovals);

        // Recent Activities
        List<Map<String, String>> recentActivities = Arrays.asList(
            Map.of("id", "1", "time", "10 mins ago", "user", "Tata Trusts", "action", "Donated ₹500,000 via NetBanking for Rural Education"),
            Map.of("id", "2", "time", "1 hour ago", "user", "Meenakshi Das", "action", "Approved Voucher VOUCH-1002 (₹120,000 Relief Kits)"),
            Map.of("id", "3", "time", "3 hours ago", "user", "Karan Malhotra", "action", "Updated progress on Project Vidya 2026 (1,450 children reached)"),
            Map.of("id", "4", "time", "5 hours ago", "user", "Ananya Gupta", "action", "Logged 8 hours of volunteering for Shiksha Mission")
        );
        summary.put("recentActivities", recentActivities);

        return summary;
    }
}
