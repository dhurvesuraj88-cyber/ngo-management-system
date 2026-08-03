package com.ngo.management.config;

import com.ngo.management.model.*;
import com.ngo.management.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final DonorRepository donorRepo;
    private final DonationRepository donationRepo;
    private final CampaignRepository campaignRepo;
    private final BeneficiaryRepository beneficiaryRepo;
    private final VolunteerRepository volunteerRepo;
    private final ProjectRepository projectRepo;
    private final EmployeeRepository employeeRepo;
    private final InventoryItemRepository inventoryRepo;
    private final FinanceRecordRepository financeRepo;
    private final ComplianceDocRepository complianceRepo;
    private final VendorRepository vendorRepo;
    private final UserRepository userRepo;
    private final NgoProfileRepository profileRepo;
    private final CsrCorporatePartnerRepository csrPartnerRepo;
    private final CsrReportRepository csrReportRepo;
    private final CsrProjectRepository csrProjectRepo;
    private final CsrFundUtilizationRepository csrUtilizationRepo;
    private final CsrEmployeeVolunteerRepository csrVolunteerRepo;
    private final DocumentRepository docRecordRepo;
    private final ComplaintRepository complaintRecordRepo;
    private final AssetRepository assetRecordRepo;
    private final EventRecordRepository eventRecordRepo;
    private final ReportRecordRepository reportRecordRepo;

    public DataInitializer(
            DonorRepository donorRepo,
            DonationRepository donationRepo,
            CampaignRepository campaignRepo,
            BeneficiaryRepository beneficiaryRepo,
            VolunteerRepository volunteerRepo,
            ProjectRepository projectRepo,
            EmployeeRepository employeeRepo,
            InventoryItemRepository inventoryRepo,
            FinanceRecordRepository financeRepo,
            ComplianceDocRepository complianceRepo,
            VendorRepository vendorRepo,
            UserRepository userRepo,
            NgoProfileRepository profileRepo,
            CsrCorporatePartnerRepository csrPartnerRepo,
            CsrReportRepository csrReportRepo,
            CsrProjectRepository csrProjectRepo,
            CsrFundUtilizationRepository csrUtilizationRepo,
            CsrEmployeeVolunteerRepository csrVolunteerRepo,
            DocumentRepository docRecordRepo,
            ComplaintRepository complaintRecordRepo,
            AssetRepository assetRecordRepo,
            EventRecordRepository eventRecordRepo,
            ReportRecordRepository reportRecordRepo) {
        this.donorRepo = donorRepo;
        this.donationRepo = donationRepo;
        this.campaignRepo = campaignRepo;
        this.beneficiaryRepo = beneficiaryRepo;
        this.volunteerRepo = volunteerRepo;
        this.projectRepo = projectRepo;
        this.employeeRepo = employeeRepo;
        this.inventoryRepo = inventoryRepo;
        this.financeRepo = financeRepo;
        this.complianceRepo = complianceRepo;
        this.vendorRepo = vendorRepo;
        this.userRepo = userRepo;
        this.profileRepo = profileRepo;
        this.csrPartnerRepo = csrPartnerRepo;
        this.csrReportRepo = csrReportRepo;
        this.csrProjectRepo = csrProjectRepo;
        this.csrUtilizationRepo = csrUtilizationRepo;
        this.csrVolunteerRepo = csrVolunteerRepo;
        this.docRecordRepo = docRecordRepo;
        this.complaintRecordRepo = complaintRecordRepo;
        this.assetRecordRepo = assetRecordRepo;
        this.eventRecordRepo = eventRecordRepo;
        this.reportRecordRepo = reportRecordRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Seed Donors
        if (donorRepo.count() == 0) {
            donorRepo.save(new Donor(null, "Tata Trusts Foundation", "csr@tatatrusts.org", "+91 9820011223", "Corporate", "AAATT1234F", 2500000.0, 12, "Active", LocalDate.of(2023, 1, 15), "Mumbai", "Total ₹25,00,000 across 12 CSR Grants (Education & Water)", "Quarterly", "Email & Monthly CSR Audit Meetings (Last Contact: 2026-07-28)", LocalDate.of(1980, 4, 1), LocalDate.of(1995, 11, 15), "Platinum VIP"));
            donorRepo.save(new Donor(null, "Rajesh Kumar", "rajesh.k@gmail.com", "+91 9811122334", "Individual", "ABCDE1234F", 150000.0, 5, "Active", LocalDate.of(2023, 3, 10), "New Delhi", "Total ₹1,50,000 contributed to Healthcare & Child Education", "Monthly Recurring", "WhatsApp & Email Receipts (Last Tax Receipt sent 2026-07-15)", LocalDate.of(1985, 11, 12), LocalDate.of(2010, 5, 20), "HNI Corporate"));
            donorRepo.save(new Donor(null, "Infosys Foundation", "grants@infosys.org", "+91 9880099887", "Corporate", "AAATI9988K", 1800000.0, 8, "Active", LocalDate.of(2023, 5, 20), "Bengaluru", "Total ₹18,00,000 for Rural Skill Empowerment Drives", "Annual Major Donor", "Official Grant Letter & Email Updates", LocalDate.of(1981, 7, 2), LocalDate.of(1998, 12, 10), "Platinum VIP"));
            donorRepo.save(new Donor(null, "Priya Sharma", "priya.s@yahoo.com", "+91 9711223344", "Individual", "XYZPK4321L", 45000.0, 3, "Active", LocalDate.of(2023, 8, 12), "Pune", "Total ₹45,000 for Emergency Flood Relief & Food Kits", "One-Time Supporter", "SMS & WhatsApp Updates", LocalDate.of(1992, 9, 25), LocalDate.of(2018, 2, 14), "Regular Supporter"));
        }

        // 2. Seed Donations
        if (donationRepo.count() == 0) {
            donationRepo.save(new Donation(null, "RCP-2026-001", "Tata Trusts Foundation", "csr@tatatrusts.org", 500000.0, "NetBanking", "Shiksha Rural Education Mission", LocalDate.of(2026, 7, 10), true, "Completed", false, "Quarterly Recurring", "CERT-80G-2026-1001", "https://sanwaad.org/certificates/80G_RCP-2026-001.pdf", true));
            donationRepo.save(new Donation(null, "RCP-2026-002", "Rajesh Kumar", "rajesh.k@gmail.com", 25000.0, "UPI", "Health & Clean Water Initiative", LocalDate.of(2026, 7, 15), true, "Completed", false, "Monthly Recurring", "CERT-80G-2026-1002", "https://sanwaad.org/certificates/80G_RCP-2026-002.pdf", true));
            donationRepo.save(new Donation(null, "RCP-2026-003", "Infosys Foundation", "grants@infosys.org", 750000.0, "NetBanking", "Women Empowerment & Micro-Grants", LocalDate.of(2026, 7, 22), true, "Completed", false, "Annual Recurring", "CERT-80G-2026-1003", "https://sanwaad.org/certificates/80G_RCP-2026-003.pdf", true));
            donationRepo.save(new Donation(null, "RCP-2026-004", "Anonymous Supporter", "anonymous@ngo.org", 10000.0, "Cash", "Emergency Flood Relief", LocalDate.of(2026, 7, 28), false, "Completed", true, "One-Time Donation", "CERT-80G-2026-1004", "https://sanwaad.org/certificates/80G_RCP-2026-004.pdf", true));
        }

        // 3. Seed Campaigns
        if (campaignRepo.count() == 0) {
            campaignRepo.save(new Campaign(null, "Shiksha Rural Education Mission", "Education", 1000000.0, 750000.0, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31), "Active", "Providing digital smart classrooms and textbooks to 2,000 rural children.", "https://images.unsplash.com/photo-1509062522246-3755977927d7?auto=format&fit=crop&w=600&q=80", "75% Target Achieved", 142, "sanwaad.shiksha@sbi", "https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=upi://pay?pa=sanwaad.shiksha@sbi&pn=Shiksha_Education_Mission", "#EducateRuralIndia #SanwaadShiksha", "Over 1,500 children provided with smart tablets and digital learning modules.", "https://sanwaad.org/reports/shiksha_education_report_2026.pdf"));
            campaignRepo.save(new Campaign(null, "Health & Clean Water Initiative", "Healthcare", 500000.0, 380000.0, LocalDate.of(2026, 3, 1), LocalDate.of(2026, 9, 30), "Active", "Installing solar RO water plants and mobile health clinics in remote villages.", "https://images.unsplash.com/photo-1576091160399-112ba8d25d1d?auto=format&fit=crop&w=600&q=80", "76% Target Achieved", 89, "sanwaad.health@sbi", "https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=upi://pay?pa=sanwaad.health@sbi&pn=Clean_Water_Drive", "#CleanWaterInitiative #SanwaadHealth", "Installed 4 solar RO plants serving 12 villages with pure drinking water.", "https://sanwaad.org/reports/clean_water_impact_2026.pdf"));
            campaignRepo.save(new Campaign(null, "Women Empowerment & Micro-Grants", "Rural Dev", 800000.0, 800000.0, LocalDate.of(2025, 6, 1), LocalDate.of(2026, 5, 31), "Completed", "Skill training in tailoring and handicraft for 500 rural women entrepreneurs.", "https://images.unsplash.com/photo-1542838132-92c53300491e?auto=format&fit=crop&w=600&q=80", "100% Target Completed", 215, "sanwaad.women@sbi", "https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=upi://pay?pa=sanwaad.women@sbi&pn=Women_Empowerment", "#NariShakti #SanwaadEmpowerment", "Successfully trained 520 women with sewing machines and self-help group seed funding.", "https://sanwaad.org/reports/women_empowerment_final_audit.pdf"));
        }

        // 4. Seed Beneficiaries
        if (beneficiaryRepo.count() == 0) {
            beneficiaryRepo.save(new Beneficiary(null, "Aarav Mehra", 12, "Male", "Education", "Alwar, Rajasthan", "XXXX-XXXX-4521", "Single Mother household, 4 dependent siblings, father deceased", "Full Scholarship & Laptop Support", "Active", LocalDate.of(2024, 2, 10), "4582-9912-4521", "ABCDE9812F", "Class 7th (Govt Secondary School Alwar)", "BPL Card #88920 (Monthly Household Income < ₹4,500)", "Enrolled in 2024 after school dropout risk due to financial crisis", "Received ₹25,000 Academic Grant, Textbooks & Uniforms in FY25", "Blood Group: O+ve; General Good Health; Covered under Ayushman Bharat Card"));
            beneficiaryRepo.save(new Beneficiary(null, "Sunita Devi", 34, "Female", "Nutrition & Healthcare", "Madhubani, Bihar", "XXXX-XXXX-8821", "Landless tenant farmer family, 3 young children", "Monthly Ration Kit & Health Insurance", "Active", LocalDate.of(2024, 4, 15), "8921-4412-8821", "XYZPD4312L", "8th Pass (Self-Help Group Member)", "BPL Card #77192 (Daily wage worker household)", "Identified during village healthcare camp intake survey", "Monthly Dry Ration Kits & Free Maternal Health Checkups", "Blood Group: B+ve; Undergoing Iron-Folic Acid Supplementation for Anemia"));
            beneficiaryRepo.save(new Beneficiary(null, "Rohan Verma", 9, "Male", "Education", "Bhopal, MP", "XXXX-XXXX-9912", "Orphaned child, staying with elderly grandmother", "Residential Hostel & Schooling", "Active", LocalDate.of(2024, 6, 1), "9912-1092-9912", "N/A (Minor)", "Class 4th (Shiksha Ashram Residential School)", "Orphaned / Extremely Poor (Zero Regular Income)", "Rescued and admitted to child care home in June 2024", "Full Boarding, Lodging, Medical Care & Schooling Sponsorship", "Blood Group: A+ve; All Childhood Vaccinations Up to Date"));
        }

        // 5. Seed Volunteers
        if (volunteerRepo.count() == 0) {
            volunteerRepo.save(new Volunteer(null, "Ananya Gupta", "ananya.g@gmail.com", "+91 9900112233", "Teaching & Curriculum", "Weekends", 120, "Shiksha Rural Education", "Active", LocalDate.of(2024, 1, 10), "Excellent", "VOL-CERT-2026-9011", "https://sanwaad.org/certificates/volunteer_Ananya_Gupta.pdf", true));
            volunteerRepo.save(new Volunteer(null, "Vikram Singh", "vikram.s@outlook.com", "+91 9811224455", "Medical & First Aid", "Full-Time", 240, "Health & Clean Water", "Active", LocalDate.of(2023, 11, 5), "Excellent", "VOL-CERT-2026-9012", "https://sanwaad.org/certificates/volunteer_Vikram_Singh.pdf", true));
            volunteerRepo.save(new Volunteer(null, "Sneha Patel", "sneha.p@gmail.com", "+91 9722334455", "Digital Marketing & Social", "Remote", 85, "Fundraising Campaigns", "Active", LocalDate.of(2024, 3, 20), "Good", "VOL-CERT-2026-9013", "https://sanwaad.org/certificates/volunteer_Sneha_Patel.pdf", true));
        }

        // 6. Seed Projects
        if (projectRepo.count() == 0) {
            projectRepo.save(new Project(null, "Project Vidya 2026", "Ananya Gupta", "Rajasthan & MP", 1500000.0, 950000.0, 2000, 1450, "In Progress", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31), "Smart Classrooms & Digital Lab Deployment in 25 Village Schools", "https://sanwaad.org/reports/project_vidya_2026_status.pdf", LocalDate.of(2026, 7, 15), 63, "Phase 1: 100% (Infrastructure Setup); Phase 2: 75% (Hardware & Tablets); Phase 3: 40% (Teacher Training)"));
            projectRepo.save(new Project(null, "Project Sanjeevani Clinic", "Dr. Ramesh Nair", "Bihar & Odisha", 800000.0, 420000.0, 5000, 3200, "In Progress", LocalDate.of(2026, 2, 1), LocalDate.of(2026, 10, 31), "Mobile Medical Van Healthcare Relief & Diagnostic Screenings", "https://sanwaad.org/reports/project_sanjeevani_clinic_audit.pdf", LocalDate.of(2026, 7, 20), 53, "Phase 1: 100% (Mobile Van Procurement); Phase 2: 60% (Free Medical Camps); Phase 3: 20% (Medicine Supply)"));
        }

        // 7. Seed Employees
        employeeRepo.save(new Employee(null, "EMP-101", "Dr. Ramesh Nair", "ramesh@ngo.org", "Operations", "Director of Operations", 85000.0, "Active"));
        employeeRepo.save(new Employee(null, "EMP-102", "Meenakshi Das", "meenakshi@ngo.org", "Finance", "Senior Accountant", 65000.0, "Active"));
        employeeRepo.save(new Employee(null, "EMP-103", "Karan Malhotra", "karan@ngo.org", "Field Work", "Field Program Lead", 55000.0, "Active"));

        // 8. Seed Inventory
        if (inventoryRepo.count() == 0) {
            inventoryRepo.save(new InventoryItem(null, "Lenovo Student Laptops", "Laptops & IT", 45, "Units", "Central Warehouse - Delhi", 1125000.0, "In Stock", 15, "Project Vidya Jaipur Camp", LocalDate.of(2026, 6, 1), 2, LocalDate.of(2026, 7, 10), "Good Condition"));
            inventoryRepo.save(new InventoryItem(null, "Winter Clothes & Woolen Blankets Batch", "Clothes & Apparels", 300, "Sets", "Regional Depot - Patna", 180000.0, "In Stock", 120, "Flood Relief Campaign Bihar", LocalDate.of(2026, 6, 15), 0, null, null));
            inventoryRepo.save(new InventoryItem(null, "Solar Powered Water Filtration Equipment", "Equipments", 20, "Units", "Regional Depot - Bhopal", 500000.0, "In Stock", 5, "Health & Clean Water Initiative", LocalDate.of(2026, 7, 1), 1, LocalDate.of(2026, 7, 20), "Good Condition"));
            inventoryRepo.save(new InventoryItem(null, "Emergency Medical Diagnostic Kits", "Medical Kits", 150, "Boxes", "Regional Depot - Patna", 300000.0, "In Stock", 50, "Mobile Medical Unit 01", LocalDate.of(2026, 7, 5), 5, LocalDate.of(2026, 7, 25), "Good Condition"));
        }

        // 9. Seed Finance Records
        financeRepo.save(new FinanceRecord(null, "VOUCH-1001", "Income", "CSR Grant", 500000.0, LocalDate.of(2026, 7, 10), "Tata Trusts Grant 1st Tranche", "Bank Transfer", "Approved"));
        financeRepo.save(new FinanceRecord(null, "VOUCH-1002", "Expense", "Relief Kits", 120000.0, LocalDate.of(2026, 7, 18), "Purchase of 200 Emergency Ration Kits", "Vendor Cheque", "Approved"));
        financeRepo.save(new FinanceRecord(null, "VOUCH-1003", "Expense", "Salaries", 205000.0, LocalDate.of(2026, 7, 30), "Staff Salary Disbursement July 2026", "Direct Credit", "Approved"));

        // 10. Seed Compliance Docs
        complianceRepo.save(new ComplianceDoc(null, "12A Registration Certificate", "12A Certificate", "12A/2021/DEL/981", LocalDate.of(2021, 4, 1), LocalDate.of(2026, 3, 31), "Income Tax Dept", "Valid"));
        complianceRepo.save(new ComplianceDoc(null, "80G Tax Exemption Certificate", "80G Approval", "80G/2021/DEL/442", LocalDate.of(2021, 4, 1), LocalDate.of(2026, 3, 31), "Income Tax Dept", "Valid"));
        complianceRepo.save(new ComplianceDoc(null, "FCRA Registration", "FCRA Registration", "03000214452022", LocalDate.of(2022, 1, 10), LocalDate.of(2027, 1, 9), "Ministry of Home Affairs", "Valid"));

        // 11. Seed Vendors
        if (vendorRepo.count() == 0) {
            vendorRepo.save(new Vendor(null, "Lenovo India Pvt Ltd", "VND-2026-101", "IT Hardware & Laptops", "Rajesh Sharma", "+91 11 4410 9900", "rajesh.s@lenovo.com", "07AAAAA0000A1Z5", "Connaught Place, New Delhi", "Active", "PO-2026-501", LocalDate.of(2026, 5, 10), 1125000.0, "45 Units Lenovo Student Laptops for Project Vidya", "Fulfilled", "INV-LEN-9912", 1125000.0, 1125000.0, 0.0, "Paid", "Bank Transfer", "Excellent", "100% On-Time Delivery Rate", "100% Quality Inspected"));
            vendorRepo.save(new Vendor(null, "Sun Pharma Lifesciences", "VND-2026-102", "Medical Supplies & Kits", "Dr. Amit Verma", "+91 22 6600 4411", "amit.verma@sunpharma.com", "27BBBBA1111B2Z3", "Andheri East, Mumbai", "Active", "PO-2026-502", LocalDate.of(2026, 6, 1), 300000.0, "150 Emergency Medical Diagnostic Kits & Pediatric Medicines", "Fulfilled", "INV-SUN-4410", 300000.0, 200000.0, 100000.0, "Partially Paid", "Bank Transfer", "Excellent", "98% On-Time Delivery Rate", "100% Quality Verified"));
            vendorRepo.save(new Vendor(null, "Apex Media & Printing Press", "VND-2026-103", "Printing & Media", "Vikram Malhotra", "+91 141 2345 678", "vikram@apexmedia.in", "08CCCCA2222C3Z1", "MI Road, Jaipur", "Active", "PO-2026-503", LocalDate.of(2026, 7, 15), 85000.0, "2000 Annual Impact Reports & Student Workbooks", "Issued", "INV-APX-8821", 85000.0, 0.0, 85000.0, "Pending Payment", "Cheque", "Good", "95% On-Time Delivery Rate", "98% Quality Inspected"));
        }

        // 12. Seed Users for All System Roles
        userRepo.save(new User(null, "admin", "System Administrator", "admin@ngo.org", "Super Admin", "IT & Management", "Active"));
        userRepo.save(new User(null, "ngoadmin", "Dr. Ramesh Nair (Director)", "director@ngo.org", "NGO Admin", "Executive Board", "Active"));
        userRepo.save(new User(null, "hrmanager", "Sneha Sharma (HR Lead)", "hr@ngo.org", "HR Manager", "Human Resources", "Active"));
        userRepo.save(new User(null, "auditor", "Statutory Auditor", "auditor@audit.org", "Auditor", "Compliance & Audit", "Active"));
        userRepo.save(new User(null, "accountant", "Meenakshi Das", "meenakshi@ngo.org", "Accountant", "Finance", "Active"));
        userRepo.save(new User(null, "user", "Standard Registered User", "user@gmail.com", "User", "Public Member", "Active"));

        // 13. Seed NGO Profile
        if (profileRepo.count() == 0) {
            profileRepo.save(new NgoProfile(
                    null,
                    "SANWAAD REHABILITATION CENTRE",
                    "DEL/TRUST/2018/88921",
                    "DL/2018/0192842",
                    "AAATS9981K",
                    "07AAATS9981K1Z5",
                    "12A/2021/DEL/981 (Valid till Mar 2026)",
                    "80G/2021/DEL/442 (Valid till Mar 2026)",
                    "03000214452022 (MHA Govt of India)",
                    "State Bank of India (Main Branch, New Delhi)",
                    "389201992812",
                    "SBIN0000691",
                    "14 Institutional Area, Lodhi Road, New Delhi - 110003",
                    "contact@sanwaad.org",
                    "+91 11 2468 9000",
                    "https://sanwaad.org",
                    "https://sanwaad.org/crm"
            ));
        }

        // 14. Seed CSR Corporate Partners
        if (csrPartnerRepo.count() == 0) {
            csrPartnerRepo.save(new CsrCorporatePartner(null, "Tata Trusts & Sons", "L28920MH1998PLC012983", "Education & Skill Development", 5000000.0, LocalDate.of(2025, 4, 1), "Rameshwar Tata", "csr@tatatrusts.org", "+91 22 6665 8282", "Active"));
            csrPartnerRepo.save(new CsrCorporatePartner(null, "Infosys Foundation", "L72200KA1981PLC004281", "Rural Healthcare & Clean Water", 3500000.0, LocalDate.of(2025, 6, 15), "Sneha Kulkarni", "foundation@infosys.com", "+91 80 2852 0261", "Active"));
            csrPartnerRepo.save(new CsrCorporatePartner(null, "HDFC Bank CSR", "L65920MH1994PLC080618", "Women Entrepreneurship & Micro-Grants", 2800000.0, LocalDate.of(2025, 8, 10), "Vikram Parekh", "csr@hdfcbank.com", "+91 22 6652 1000", "Active"));
        }

        // 15. Seed CSR Reports
        if (csrReportRepo.count() == 0) {
            csrReportRepo.save(new CsrReport(null, "Annual Impact Assessment FY 2025-26", "Annual Impact Assessment", "FY 2025-26", "Tata Trusts & Sons", LocalDate.of(2026, 3, 31), "KPMG India LLP", "Approved"));
            csrReportRepo.save(new CsrReport(null, "MCA Form CSR-1 Compliance Filing", "MCA CSR-1 Compliance", "FY 2025-26", "Sanwaad Rehabilitation Centre", LocalDate.of(2026, 1, 15), "Ernst & Young LLP", "Submitted"));
            csrReportRepo.save(new CsrReport(null, "Mid-Term Rural Water Project Audit", "Financial Audit", "FY 2025-26", "Infosys Foundation", LocalDate.of(2025, 11, 20), "Deloitte India", "Approved"));
        }

        // 16. Seed CSR Projects
        if (csrProjectRepo.count() == 0) {
            csrProjectRepo.save(new CsrProject(null, "Smart Education & Computer Labs", "Tata Trusts & Sons", "Jaipur, Rajasthan", 2500000.0, 1800000.0, 1500, 1100, LocalDate.of(2025, 4, 1), LocalDate.of(2026, 3, 31), "In Progress"));
            csrProjectRepo.save(new CsrProject(null, "Clean Drinking Water Systems", "Infosys Foundation", "Bhopal, Madhya Pradesh", 2000000.0, 2000000.0, 3000, 3000, LocalDate.of(2025, 6, 1), LocalDate.of(2025, 12, 31), "Completed"));
            csrProjectRepo.save(new CsrProject(null, "Women Micro-Entrepreneurship Drive", "HDFC Bank CSR", "Lucknow, Uttar Pradesh", 1500000.0, 750000.0, 500, 250, LocalDate.of(2025, 9, 1), LocalDate.of(2026, 8, 31), "In Progress"));
        }

        // 17. Seed CSR Fund Utilization
        if (csrUtilizationRepo.count() == 0) {
            csrUtilizationRepo.save(new CsrFundUtilization(null, "VOUCH-CSR-101", "Tata Trusts & Sons", "Smart Education & Computer Labs", "Direct Project Equipment", 450000.0, LocalDate.of(2025, 10, 12), "INV-TATA-8891", "Approved"));
            csrUtilizationRepo.save(new CsrFundUtilization(null, "VOUCH-CSR-102", "Infosys Foundation", "Clean Drinking Water Systems", "Training & Capacity", 120000.0, LocalDate.of(2025, 11, 05), "INV-INFY-2918", "Verified"));
            csrUtilizationRepo.save(new CsrFundUtilization(null, "VOUCH-CSR-103", "HDFC Bank CSR", "Women Micro-Entrepreneurship Drive", "Logistics & Field Setup", 85000.0, LocalDate.of(2026, 01, 20), "INV-HDFC-9912", "Approved"));
        }

        // 18. Seed CSR Employee Volunteering
        if (csrVolunteerRepo.count() == 0) {
            csrVolunteerRepo.save(new CsrEmployeeVolunteer(null, "Tata Digital Literacy Camp", "Tata Trusts & Sons", 35, 280, "Tech Mentorship", "Jaipur High School", LocalDate.of(2025, 11, 15), "Completed"));
            csrVolunteerRepo.save(new CsrEmployeeVolunteer(null, "Infosys Green Plantation Drive", "Infosys Foundation", 50, 200, "Plantation Drive", "Bhopal Eco Park", LocalDate.of(2025, 12, 10), "Completed"));
            csrVolunteerRepo.save(new CsrEmployeeVolunteer(null, "HDFC Financial Literacy Drive", "HDFC Bank CSR", 25, 150, "Teaching", "Lucknow Community Hall", LocalDate.of(2026, 02, 05), "Completed"));
        }

        // 19. Seed Document Management Records (7 Categories)
        if (docRecordRepo.count() == 0) {
            // 1. Agreements
            docRecordRepo.save(new DocumentRecord(null, "Tata Trusts CSR Partnership Agreement FY26", "Agreements", "PDF", "3.4 MB", "Tata Trusts Foundation", LocalDate.of(2025, 4, 1), "Dr. Ramesh Nair", "https://sanwaad.org/docs/agreements/tata_csr_mou.pdf", "Active"));
            docRecordRepo.save(new DocumentRecord(null, "Infosys Foundation Water Project MoU", "Agreements", "PDF", "2.8 MB", "Infosys Foundation", LocalDate.of(2025, 6, 15), "Dr. Ramesh Nair", "https://sanwaad.org/docs/agreements/infosys_mou.pdf", "Active"));

            // 2. Certification
            docRecordRepo.save(new DocumentRecord(null, "Section 12A Tax Exemption Order Certificate", "Certification", "PDF", "1.2 MB", "Income Tax Department India", LocalDate.of(2021, 3, 20), "Meenakshi Das", "https://sanwaad.org/docs/cert/12A_certificate.pdf", "Active"));
            docRecordRepo.save(new DocumentRecord(null, "Section 80G Tax Exemption Approval Order", "Certification", "PDF", "1.5 MB", "Income Tax Department India", LocalDate.of(2021, 3, 20), "Meenakshi Das", "https://sanwaad.org/docs/cert/80G_certificate.pdf", "Active"));
            docRecordRepo.save(new DocumentRecord(null, "FCRA Foreign Grants Registration License", "Certification", "PDF", "2.1 MB", "Ministry of Home Affairs", LocalDate.of(2022, 1, 10), "Dr. Ramesh Nair", "https://sanwaad.org/docs/cert/fcra_license.pdf", "Active"));

            // 3. Images
            docRecordRepo.save(new DocumentRecord(null, "Smart Education Classroom Inauguration Gallery", "Images", "JPG", "12.5 MB", "Shiksha Rural Mission", LocalDate.of(2025, 8, 12), "Karan Malhotra", "https://sanwaad.org/gallery/classroom_inauguration.jpg", "Active"));
            docRecordRepo.save(new DocumentRecord(null, "Medical Relief Camp Field High Resolution Photos", "Images", "PNG", "8.9 MB", "Health & Water Drive", LocalDate.of(2025, 9, 25), "Sneha Patel", "https://sanwaad.org/gallery/medical_camp.png", "Active"));

            // 4. Videos
            docRecordRepo.save(new DocumentRecord(null, "Annual Beneficiary Impact Documentary Video", "Videos", "MP4", "145.0 MB", "Sanwaad Rehabilitation Centre", LocalDate.of(2026, 1, 10), "PR Media Team", "https://sanwaad.org/media/impact_documentary.mp4", "Active"));
            docRecordRepo.save(new DocumentRecord(null, "Rural Solar Power Inverter Installation Footage", "Videos", "MP4", "88.4 MB", "Solar Smart Classrooms", LocalDate.of(2025, 11, 05), "Field Operations", "https://sanwaad.org/media/solar_installation.mp4", "Active"));

            // 5. Project Documents
            docRecordRepo.save(new DocumentRecord(null, "Project Vidya 2026 Detailed Proposal & DPR", "Project Documents", "DOCX", "4.6 MB", "Project Vidya 2026", LocalDate.of(2025, 5, 01), "Priya Nair", "https://sanwaad.org/docs/projects/vidya_proposal.docx", "Active"));
            docRecordRepo.save(new DocumentRecord(null, "Clean Water Well Construction Engineering Blueprint", "Project Documents", "PDF", "7.2 MB", "Rural Water Initiative", LocalDate.of(2025, 7, 18), "Sunil Mehta", "https://sanwaad.org/docs/projects/water_blueprint.pdf", "Active"));

            // 6. Policies
            docRecordRepo.save(new DocumentRecord(null, "Sanwaad Rehabilitation Governance & Ethics Policy", "Policies", "PDF", "1.8 MB", "Executive Governance Board", LocalDate.of(2024, 1, 01), "Sneha Sharma", "https://sanwaad.org/docs/policies/governance_ethics.pdf", "Active"));
            docRecordRepo.save(new DocumentRecord(null, "Child Protection & Safeguarding Policy Guidelines", "Policies", "PDF", "2.3 MB", "HR & Legal Committee", LocalDate.of(2024, 2, 15), "Sneha Sharma", "https://sanwaad.org/docs/policies/child_protection.pdf", "Active"));

            // 7. Audit Files
            docRecordRepo.save(new DocumentRecord(null, "Statutory Audited Financial Statement FY 2024-25", "Audit Files", "PDF", "5.4 MB", "KPMG India LLP", LocalDate.of(2025, 9, 30), "Meenakshi Das", "https://sanwaad.org/docs/audit/audited_financials_FY25.pdf", "Active"));
            docRecordRepo.save(new DocumentRecord(null, "FCRA Annual Return Form FC-4 Audit Filing", "Audit Files", "PDF", "3.1 MB", "Ministry of Home Affairs", LocalDate.of(2025, 12, 15), "Meenakshi Das", "https://sanwaad.org/docs/audit/fc4_return_audit.pdf", "Active"));
        }

        // 20. Seed Complaints & Suggestions Box Records
        if (complaintRecordRepo.count() == 0) {
            // Complaints
            complaintRecordRepo.save(new ComplaintRecord(null, "TKT-10021", "Complaint", "Suresh Kumar", "suresh.k@gmail.com", "+91 9822334411", "Service Delivery", "High", "Delay in Solar Inverter Maintenance at Jaipur Centre", "Solar inverter unit in Jaipur school experienced power outage for 3 days without response.", LocalDate.of(2026, 7, 20), "Karan Malhotra", "Technician dispatched and solar battery replaced. Power restored.", LocalDate.of(2026, 7, 22), 2, 5, "Resolved"));
            complaintRecordRepo.save(new ComplaintRecord(null, "TKT-10022", "Complaint", "Anita Verma", "anita.v@yahoo.com", "+91 9811223344", "Financial Transparency", "Medium", "Delay in Receiving 80G Tax Exemption Receipt", "Donated ₹25,000 on June 15th but 80G receipt was not emailed.", LocalDate.of(2026, 7, 25), "Meenakshi Das", "Receipt generated manually and re-sent via email with digital signature.", LocalDate.of(2026, 7, 26), 1, 5, "Resolved"));
            complaintRecordRepo.save(new ComplaintRecord(null, "TKT-10023", "Complaint", "Rohan Gupta", "rohan.g@gmail.com", "+91 9833445566", "Staff Conduct", "Critical", "Improper Verification Behavior at Registration Desk", "Front desk coordinator requested unnecessary original documents.", LocalDate.of(2026, 8, 01), "Sneha Sharma", "Investigating grievance with HR committee. Staff counseled.", null, null, null, "Under Investigation"));

            // Suggestions
            complaintRecordRepo.save(new ComplaintRecord(null, "TKT-10024", "Suggestion", "Rameshwar Tata", "ramesh@tatatrusts.org", "+91 22 6665 8282", "Service Delivery", "Low", "Introduce QR Code Scanning for Instant 80G Receipts", "Suggesting automated WhatsApp 80G tax receipt PDF delivery upon UPI donation.", LocalDate.of(2026, 7, 10), "Dr. Ramesh Nair", "Approved by IT team for implementation in Q3.", LocalDate.of(2026, 7, 15), 5, 5, "Resolved"));
            complaintRecordRepo.save(new ComplaintRecord(null, "TKT-10025", "Suggestion", "Sneha Patel", "sneha.p@volunteer.org", "+91 9844556677", "Facility & Infrastructure", "Medium", "Install Mobile Solar Chargers at Remote Medical Camps", "Remote village health camps lack power outlets for mobile health monitoring devices.", LocalDate.of(2026, 7, 28), "Karan Malhotra", "Proposal forwarded to Operations for procurement.", null, null, null, "Pending"));
        }

        // 21. Seed Asset Management Records (Computers, Vehicles, Furniture, Office Equipment, Maintenance & Depreciation)
        if (assetRecordRepo.count() == 0) {
            // 1. Computers
            assetRecordRepo.save(new AssetRecord(null, "AST-COMP-01", "Dell Latitude 5440 Workstation Laptop", "Computers", "SN-DELL-991823", "HQ Delhi Office", "Priya Sharma (IT Lead)", LocalDate.of(2024, 3, 15), 75000.0, 52500.0, 15.0, "Straight Line", LocalDate.of(2026, 1, 10), LocalDate.of(2026, 9, 15), "Dell ProSupport India", 2500.0, "Excellent", "Active"));
            assetRecordRepo.save(new AssetRecord(null, "AST-COMP-02", "HP ProLiant Rack Server ML350", "Computers", "SN-HP-SERVER-8812", "HQ Server Room", "IT Infrastructure Dept", LocalDate.of(2023, 6, 20), 220000.0, 132000.0, 20.0, "Straight Line", LocalDate.of(2025, 12, 05), LocalDate.of(2026, 8, 20), "Hewlett Packard Enterprise", 8500.0, "Good", "Active"));
            assetRecordRepo.save(new AssetRecord(null, "AST-COMP-03", "Lenovo ThinkPad Smart Classroom Laptops (Batch 10)", "Computers", "SN-LENOVO-BATCH-04", "Jaipur Centre", "School Program Manager", LocalDate.of(2025, 1, 10), 380000.0, 323000.0, 15.0, "Straight Line", LocalDate.of(2026, 2, 01), LocalDate.of(2026, 10, 10), "Lenovo Care Service", 4500.0, "Good", "Active"));

            // 2. Vehicles
            assetRecordRepo.save(new AssetRecord(null, "AST-VEH-01", "Force Traveller Mobile Medical Ambulance Unit", "Vehicles", "RJ-14-UB-9912", "Jaipur Health Field", "Ramesh Driver / Health Unit", LocalDate.of(2022, 8, 10), 1450000.0, 870000.0, 10.0, "Declining Balance", LocalDate.of(2026, 5, 20), LocalDate.of(2026, 11, 20), "Force Motors Authorized Service", 18500.0, "Good", "Active"));
            assetRecordRepo.save(new AssetRecord(null, "AST-VEH-02", "Mahindra Bolero Pickup Relief Goods Van", "Vehicles", "UP-32-BZ-4410", "Lucknow Distribution Centre", "Logistics Field Officer", LocalDate.of(2023, 11, 05), 890000.0, 623000.0, 10.0, "Declining Balance", LocalDate.of(2026, 6, 15), LocalDate.of(2026, 12, 15), "Mahindra Service Centre", 12000.0, "Good", "Active"));

            // 3. Furniture
            assetRecordRepo.save(new AssetRecord(null, "AST-FURN-01", "Executive Ergonomic Office Mesh Chairs (Set of 25)", "Furniture", "SN-FURN-CHAIR-25", "HQ Delhi Office", "Administration Dept", LocalDate.of(2023, 2, 10), 125000.0, 87500.0, 10.0, "Straight Line", LocalDate.of(2025, 8, 12), LocalDate.of(2026, 8, 12), "Godrej Interio", 1500.0, "Good", "Active"));
            assetRecordRepo.save(new AssetRecord(null, "AST-FURN-02", "Teak Wood Conference Boardroom Table (16 Seater)", "Furniture", "SN-FURN-CONF-01", "HQ Boardroom", "Executive Office", LocalDate.of(2022, 5, 01), 95000.0, 57000.0, 10.0, "Straight Line", LocalDate.of(2025, 5, 01), LocalDate.of(2027, 5, 01), "Godrej Interio", 0.0, "Excellent", "Active"));

            // 4. Office Equipment
            assetRecordRepo.save(new AssetRecord(null, "AST-EQP-01", "50 KVA Silent Diesel Generator Unit", "Office Equipment", "SN-KIRLOSKAR-50KVA", "HQ Power Backup Shed", "Facility Maintenance", LocalDate.of(2021, 9, 20), 450000.0, 225000.0, 12.5, "Declining Balance", LocalDate.of(2026, 4, 10), LocalDate.of(2026, 10, 10), "Kirloskar Oil Engines", 14000.0, "Good", "Active"));
            assetRecordRepo.save(new AssetRecord(null, "AST-EQP-02", "Canon Heavy Duty Digital Photocopier & Scanner", "Office Equipment", "SN-CANON-IR3225", "HQ Printing Room", "Admin & Dispatch", LocalDate.of(2024, 1, 15), 180000.0, 144000.0, 15.0, "Straight Line", LocalDate.of(2026, 7, 01), LocalDate.of(2026, 11, 01), "Canon India AMC", 5500.0, "Needs Repair", "In Maintenance"));
        }

        // 22. Seed Event Management Records
        if (eventRecordRepo.count() == 0) {
            eventRecordRepo.save(new EventRecord(null, "Annual NGO Fundraiser & Philanthropy Gala 2026", "Fundraiser", LocalDate.of(2026, 10, 15), "Taj Palace Convention Centre, Mumbai", "Ananya Gupta", "Invitation Sent", 500, "https://sanwaad.org/invites/gala_2026_invitation.pdf", "Dispatched to 500 Corporate & HNI Donors", 380, 400, 0.0, 350, 92, "Excellent", "98% attendees praised the keynote, venue arrangements, and impact presentation", 500000.0, 420000.0, "Catering, Stage AV & Printing"));
            eventRecordRepo.save(new EventRecord(null, "Rural Health Checkup & Free Medicine Camp", "Medical Camp", LocalDate.of(2026, 8, 20), "Community Hall, Madhubani Bihar", "Dr. Ramesh Nair", "Ongoing", 800, "https://sanwaad.org/invites/health_camp_bihar.pdf", "Distributed via Village Panchayats", 650, 800, 0.0, 580, 89, "Excellent", "Over 580 villagers received free diagnostic screenings and pediatric medication", 250000.0, 195000.0, "Medicines, Diagnostic Kits & Transport"));
            eventRecordRepo.save(new EventRecord(null, "Women Entrepreneurship & Skill Workshop", "Workshop", LocalDate.of(2026, 6, 10), "Self-Help Group Centre, Bhopal MP", "Sneha Patel", "Completed", 200, "https://sanwaad.org/invites/women_workshop_bhopal.pdf", "Sent to 200 Registered SHG Members", 195, 200, 150.0, 190, 97, "Good", "Participants successfully learned digital bookkeeping and handicraft marketing", 120000.0, 110000.0, "Trainer Fees, Sewing Toolkits & Refreshments"));
        }

        // 23. Seed Reports & Analytics Records (10 Sub-Modules)
        if (reportRecordRepo.count() == 0) {
            reportRecordRepo.save(new ReportRecord(null, "Executive MIS KPI Dashboard & System Overview FY 2025-26", "MIS Dashboard", "FY 2025-26", LocalDate.of(2026, 3, 31), "Statutory Audit Team", "PDF / Excel", "3.2 MB", "https://sanwaad.org/reports/mis_executive_dashboard_2026.pdf", "Comprehensive MIS performance indicators, operational metrics & compliance audit", "Published"));
            reportRecordRepo.save(new ReportRecord(null, "Annual Donation Ledger & 80G Tax Certificates Audit", "Donation Reports", "FY 2025-26", LocalDate.of(2026, 3, 31), "Finance & Accounts Dept", "Excel (.xlsx)", "1.8 MB", "https://sanwaad.org/reports/donation_80g_audit_2026.xlsx", "Audited online/offline donations, 80G tax exemption receipts & recurring subscriptions", "Approved"));
            reportRecordRepo.save(new ReportRecord(null, "Donor Retention, LTV & CSR Corporate Contributor Summary", "Donor Reports", "FY 2025-26", LocalDate.of(2026, 3, 15), "Donor Relations Lead", "PDF", "1.4 MB", "https://sanwaad.org/reports/donor_retention_summary_2026.pdf", "Segmentation of Corporate CSR partners, HNI contributors & donor engagement logs", "Approved"));
            reportRecordRepo.save(new ReportRecord(null, "Beneficiary Impact Demographics & PM-JAY Ayushman Card Audit", "Beneficiary Reports", "FY 2025-26", LocalDate.of(2026, 2, 28), "Program Implementation Lead", "PDF / CSV", "4.1 MB", "https://sanwaad.org/reports/beneficiary_demographics_2026.pdf", "8,450 Aadhaar/PAN verified beneficiary profiles, BPL tiers & healthcare enrollment", "Published"));
            reportRecordRepo.save(new ReportRecord(null, "Volunteer Force Service Hours & Certificate Audit Log", "Volunteer Reports", "FY 2025-26", LocalDate.of(2026, 3, 20), "HR & Volunteer Manager", "Excel (.xlsx)", "950 KB", "https://sanwaad.org/reports/volunteer_hours_audit_2026.xlsx", "4,450 service hours logged, performance rating matrix & appreciation certificates", "Approved"));
            reportRecordRepo.save(new ReportRecord(null, "Audited Financial Statements & Balance Sheet FY 2025-26", "Financial Reports", "FY 2025-26", LocalDate.of(2026, 3, 31), "Statutory Auditor (CA)", "PDF", "2.8 MB", "https://sanwaad.org/reports/audited_financial_balance_sheet_2026.pdf", "Income & expense ledgers, 5.4% admin expense cap compliance & balance sheet audit", "Published"));
            reportRecordRepo.save(new ReportRecord(null, "Fundraising Campaign Goal Progress & QR Payment Audit", "Campaign Reports", "FY 2025-26", LocalDate.of(2026, 3, 10), "Marketing & Campaign Manager", "PDF", "1.6 MB", "https://sanwaad.org/reports/campaign_progress_audit_2026.pdf", "Shiksha, Clean Water & Women Empowerment campaign progress bars & UPI QR analytics", "Approved"));
            reportRecordRepo.save(new ReportRecord(null, "Field Project Milestone Completion & Spent vs Budget Report", "Project Reports", "FY 2025-26", LocalDate.of(2026, 3, 25), "Project Director", "PDF", "2.2 MB", "https://sanwaad.org/reports/project_milestone_completion_2026.pdf", "Project Vidya (63%) & Sanjeevani Clinic (53%) phase milestone tracking & budget audits", "Published"));
            reportRecordRepo.save(new ReportRecord(null, "Corporate CSR Impact & SEBI BRSR Core Compliance Report", "CSR Reports", "FY 2025-26", LocalDate.of(2026, 3, 31), "CSR Governance Officer", "PDF", "3.5 MB", "https://sanwaad.org/reports/csr_impact_brsr_report_2026.pdf", "Tata Trusts, Infosys Foundation & HDFC Bank Form 12A fund utilization certificates", "Published"));
            reportRecordRepo.save(new ReportRecord(null, "FCRA Foreign Contribution MHA Form FC-4 Annual Filing", "FCRA Reports", "FY 2025-26", LocalDate.of(2026, 3, 31), "Legal & FCRA Compliance Officer", "PDF", "1.2 MB", "https://sanwaad.org/reports/fcra_mha_form_fc4_filing_2026.pdf", "State Bank of India NDMB FCRA A/C receipts & Ministry of Home Affairs filing return", "Published"));
        }
    }
}
