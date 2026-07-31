package com.ngo.donation.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.json.JSONObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.donation.dto.request.CreateDonationRequest;
import com.ngo.donation.dto.request.CreateRecurringScheduleRequest;
import com.ngo.donation.dto.request.DonationReportRequest;
import com.ngo.donation.dto.request.DonationSearchRequest;
import com.ngo.donation.dto.request.UpdateDonationRequest;
import com.ngo.donation.dto.request.UpdateRecurringScheduleRequest;
import com.ngo.donation.dto.request.VerifyRazorpayPaymentRequest;
import com.ngo.donation.dto.request.VerifyStripePaymentRequest;
import com.ngo.donation.dto.response.DashboardStatsResponse;
import com.ngo.donation.dto.response.Donation80GReceiptResponse;
import com.ngo.donation.dto.response.DonationCertificateResponse;
import com.ngo.donation.dto.response.DonationReceiptResponse;
import com.ngo.donation.dto.response.DonationReportResponse;
import com.ngo.donation.dto.response.DonationResponse;
import com.ngo.donation.dto.response.DonationTrendPoint;
import com.ngo.donation.dto.response.PagedResponse;
import com.ngo.donation.dto.response.PaymentOrderResponse;
import com.ngo.donation.dto.response.RecurringScheduleResponse;
import com.ngo.donation.dto.response.ReportRow;
import com.ngo.donation.dto.response.TopDonorSummary;
import com.ngo.donation.entity.Donation;
import com.ngo.donation.entity.Donation80GReceipt;
import com.ngo.donation.entity.DonationCertificate;
import com.ngo.donation.entity.DonationOfflineCollection;
import com.ngo.donation.entity.DonationOnlinePayment;
import com.ngo.donation.entity.DonationReceipt;
import com.ngo.donation.entity.DonationRecurringSchedule;
import com.ngo.donation.entity.enums.DonationCategory;
import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonationStatus;
import com.ngo.donation.entity.enums.DonationType;
import com.ngo.donation.entity.enums.ExportFormat;
import com.ngo.donation.entity.enums.RecurringFrequency;
import com.ngo.donation.entity.enums.RecurringStatus;
import com.ngo.donation.gateway.GatewayOrderResult;
import com.ngo.donation.gateway.RazorpayGatewayService;
import com.ngo.donation.gateway.StripeGatewayService;
import com.ngo.donation.mail.DonationMailService;
import com.ngo.donation.mapper.Donation80GReceiptMapper;
import com.ngo.donation.mapper.DonationCertificateMapper;
import com.ngo.donation.mapper.DonationMapper;
import com.ngo.donation.mapper.DonationReceiptMapper;
import com.ngo.donation.mapper.OfflineCollectionMapper;
import com.ngo.donation.mapper.OnlinePaymentMapper;
import com.ngo.donation.mapper.RecurringScheduleMapper;
import com.ngo.donation.pdf.DonationDocumentPdfGenerator;
import com.ngo.donation.report.DonationReportExporter;
import com.ngo.donation.repository.Donation80GReceiptRepository;
import com.ngo.donation.repository.DonationCertificateRepository;
import com.ngo.donation.repository.DonationOfflineCollectionRepository;
import com.ngo.donation.repository.DonationOnlinePaymentRepository;
import com.ngo.donation.repository.DonationReceiptRepository;
import com.ngo.donation.repository.DonationRecurringScheduleRepository;
import com.ngo.donation.repository.DonationRepository;
import com.ngo.donation.service.DonationService;
import com.ngo.donation.specification.DonationSpecification;
import com.ngo.donation.storage.DonationFileStorageService;
import com.ngo.fundraising.entity.Campaign;
import com.ngo.fundraising.repository.CampaignRepository;
import com.ngo.profile.entity.Ngo;
import com.ngo.profile.entity.NgoBranch;
import com.ngo.profile.entity.NgoTaxDetails;
import com.ngo.profile.entity.NgoTaxExemption;
import com.ngo.profile.exception.BusinessRuleViolationException;
import com.ngo.profile.exception.ResourceNotFoundException;
import com.ngo.profile.repository.NgoBranchRepository;
import com.ngo.profile.repository.NgoRepository;
import com.ngo.profile.repository.NgoTaxDetailsRepository;
import com.ngo.profile.repository.NgoTaxExemptionRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class DonationServiceImpl implements DonationService {

	
	private final CampaignRepository campaignRepository;
    // ============================
    // Repositories
    // ============================

    private final NgoRepository ngoRepository;
    private final NgoBranchRepository branchRepository;
    private final NgoTaxDetailsRepository taxDetailsRepository;
    private final NgoTaxExemptionRepository taxExemptionRepository;
    private final DonationRepository donationRepository;
    private final DonationOnlinePaymentRepository onlinePaymentRepository;
    private final DonationOfflineCollectionRepository offlineCollectionRepository;
    private final DonationReceiptRepository donationReceiptRepository;
    private final Donation80GReceiptRepository donation80GReceiptRepository;
    private final DonationCertificateRepository donationCertificateRepository;
    private final DonationRecurringScheduleRepository recurringScheduleRepository;

    // ============================
    // Mappers
    // ============================

    private final DonationMapper donationMapper;
    private final OnlinePaymentMapper onlinePaymentMapper;
    private final OfflineCollectionMapper offlineCollectionMapper;
    private final DonationReceiptMapper donationReceiptMapper;
    private final Donation80GReceiptMapper donation80GReceiptMapper;
    private final DonationCertificateMapper donationCertificateMapper;
    private final RecurringScheduleMapper recurringScheduleMapper;

    // ============================
    // Document generation
    // ============================

    private final DonationDocumentPdfGenerator pdfGenerator;
    private final DonationFileStorageService fileStorageService;
    private final DonationMailService mailService;

    // ============================
    // Payment Gateways
    // ============================

    private final RazorpayGatewayService razorpayGatewayService;
    private final StripeGatewayService stripeGatewayService;

    // ============================
    // Reports
    // ============================

    private final DonationReportExporter reportExporter;

    // ============================================================
    // PRIVATE HELPERS
    // ============================================================

    private Ngo getNgoEntity(Long ngoId) {

        Ngo ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new ResourceNotFoundException("NGO not found."));

        if (ngo.isDeleted()) {
            throw new ResourceNotFoundException("NGO not found.");
        }

        return ngo;
    }

    private Donation getDonationEntity(Long ngoId, Long donationId) {

        return donationRepository.findByNgoIdAndIdAndDeletedFalse(ngoId, donationId)
                .orElseThrow(() -> new ResourceNotFoundException("Donation not found."));
    }

    private DonationRecurringSchedule getRecurringScheduleEntity(Long ngoId, Long scheduleId) {

        return recurringScheduleRepository.findByNgoIdAndIdAndDeletedFalse(ngoId, scheduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Recurring donation schedule not found."));
    }

    /**
     * Native/aggregate query results can come back as different
     * {@link Number} subtypes depending on the JDBC driver and whether
     * the query was JPQL or native SQL — these two helpers normalize
     * either case rather than risking a {@link ClassCastException} on
     * a hard cast.
     */
    private BigDecimal toBigDecimal(Object value) {

        if (value == null) {
            return BigDecimal.ZERO;
        }

        if (value instanceof BigDecimal bigDecimal) {
            return bigDecimal;
        }

        return new BigDecimal(value.toString());
    }

    private long toLong(Object value) {
        return value == null ? 0L : ((Number) value).longValue();
    }

    private NgoBranch resolveBranch(Long ngoId, Long branchId) {

        if (branchId == null) {
            return null;
        }

        return branchRepository.findByNgoIdAndIdAndDeletedFalse(ngoId, branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found."));
    }

    /**
     * Enforces the rules that only make sense once both
     * {@code donationType} and the category/child-detail fields are
     * known together — the kind of check bean validation on a single
     * DTO field can't express.
     */
    private void validateDonationBusinessRules(DonationType donationType,
                                               DonationCategory category,
                                               String customCategoryName,
                                               boolean onlinePaymentPresent,
                                               boolean offlineCollectionPresent) {

        if (category == DonationCategory.CUSTOM
                && (customCategoryName == null || customCategoryName.isBlank())) {
            throw new BusinessRuleViolationException(
                    "Custom category name is required when category is CUSTOM.");
        }

        if (donationType == DonationType.ONLINE && offlineCollectionPresent) {
            throw new BusinessRuleViolationException(
                    "Offline collection details cannot be provided for an online donation.");
        }

        if (donationType == DonationType.OFFLINE) {

            if (onlinePaymentPresent) {
                throw new BusinessRuleViolationException(
                        "Online payment details cannot be provided for an offline donation.");
            }

            if (!offlineCollectionPresent) {
                throw new BusinessRuleViolationException(
                        "Offline collection details are required for an offline donation.");
            }
        }
    }

    /**
     * Format: {@code DON-<year>-<6-digit sequence>}, e.g.
     * {@code DON-2026-000047}. Looped against
     * {@code existsByDonationNumber} to stay correct even if two
     * requests race for the same sequence value.
     */
    private String generateDonationNumber() {

        String prefix = "DON-" + LocalDate.now().getYear() + "-";

        long sequence = donationRepository.countByDonationNumberStartingWith(prefix) + 1;

        String candidate;

        do {
            candidate = prefix + String.format("%06d", sequence);
            sequence++;
        } while (donationRepository.existsByDonationNumber(candidate));

        return candidate;
    }

    // ============================================================
    // Donation CRUD
    // ============================================================

    @Override
    public DonationResponse createDonation(Long ngoId, CreateDonationRequest request) {

        Ngo ngo = getNgoEntity(ngoId);

        validateDonationBusinessRules(
                request.getDonationType(),
                request.getCategory(),
                request.getCustomCategoryName(),
                request.getOnlinePayment() != null,
                request.getOfflineCollection() != null);

        Donation donation = donationMapper.toEntity(request);
        donation.setNgo(ngo);
        donation.setDonationNumber(generateDonationNumber());
        donation.setStatus(request.getDonationType() == DonationType.OFFLINE
                ? DonationStatus.SUCCESS
                : DonationStatus.PENDING);

        if (request.getCampaignId() != null) {
            Campaign campaign = campaignRepository.findById(request.getCampaignId())
                    .orElseThrow(() ->
                            ResourceNotFoundException.forEntity(
                                    "Campaign",
                                    request.getCampaignId()));

            donation.setCampaign(campaign);
        }

        donation = donationRepository.save(donation);

        if (request.getDonationType() == DonationType.ONLINE) {

            DonationOnlinePayment onlinePayment =
                    onlinePaymentMapper.toEntity(request.getOnlinePayment(), request.getMode());
            onlinePayment.setDonation(donation);
            onlinePayment = onlinePaymentRepository.save(onlinePayment);
            donation.setOnlinePayment(onlinePayment);

        } else {

            NgoBranch branch = resolveBranch(ngoId, request.getOfflineCollection().getBranchId());

            DonationOfflineCollection offlineCollection =
                    offlineCollectionMapper.toEntity(request.getOfflineCollection(), branch);
            offlineCollection.setDonation(donation);
            offlineCollection = offlineCollectionRepository.save(offlineCollection);
            donation.setOfflineCollection(offlineCollection);
        }

        return donationMapper.toResponse(donation);
    }

    @Override
    public DonationResponse updateDonation(Long ngoId, Long donationId, UpdateDonationRequest request) {

        getNgoEntity(ngoId);

        Donation donation = getDonationEntity(ngoId, donationId);

        DonationType donationType = request.getDonationType() != null
                ? request.getDonationType()
                : donation.getDonationType();

        DonationCategory category = request.getCategory() != null
                ? request.getCategory()
                : donation.getCategory();

        validateDonationBusinessRules(
                donationType,
                category,
                request.getCustomCategoryName(),
                request.getOnlinePayment() != null,
                request.getOfflineCollection() != null);

        donationMapper.updateEntity(request, donation);

        if (request.getCampaignId() != null) {
            Campaign campaign = campaignRepository.findById(request.getCampaignId())
                    .orElseThrow(() ->
                            ResourceNotFoundException.forEntity(
                                    "Campaign",
                                    request.getCampaignId()));

            donation.setCampaign(campaign);
        } else {
            donation.setCampaign(null);
        }

        if (donationType == DonationType.ONLINE && request.getOnlinePayment() != null) {

            DonationOnlinePayment onlinePayment = donation.getOnlinePayment();

            if (onlinePayment == null) {
                onlinePayment = onlinePaymentMapper.toEntity(request.getOnlinePayment(), donation.getMode());
                onlinePayment.setDonation(donation);
            } else {
                onlinePaymentMapper.updateEntity(request.getOnlinePayment(), onlinePayment);
            }

            onlinePayment = onlinePaymentRepository.save(onlinePayment);
            donation.setOnlinePayment(onlinePayment);
        }

        if (donationType == DonationType.OFFLINE && request.getOfflineCollection() != null) {

            NgoBranch branch = resolveBranch(ngoId, request.getOfflineCollection().getBranchId());
            DonationOfflineCollection offlineCollection = donation.getOfflineCollection();

            if (offlineCollection == null) {
                offlineCollection = offlineCollectionMapper.toEntity(request.getOfflineCollection(), branch);
                offlineCollection.setDonation(donation);
            } else {
                offlineCollectionMapper.updateEntity(request.getOfflineCollection(), offlineCollection, branch);
            }

            offlineCollection = offlineCollectionRepository.save(offlineCollection);
            donation.setOfflineCollection(offlineCollection);
        }

        donation = donationRepository.save(donation);

        return donationMapper.toResponse(donation);
    }

    @Override
    @Transactional(readOnly = true)
    public DonationResponse getDonation(Long ngoId, Long donationId) {

        getNgoEntity(ngoId);

        return donationMapper.toResponse(getDonationEntity(ngoId, donationId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DonationResponse> getAllDonations(Long ngoId) {

        getNgoEntity(ngoId);

        return donationRepository.findByNgoIdAndDeletedFalse(ngoId)
                .stream()
                .map(donationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteDonation(Long ngoId, Long donationId) {

        getNgoEntity(ngoId);

        Donation donation = getDonationEntity(ngoId, donationId);

        donation.setDeleted(true);

        donationRepository.save(donation);
    }

    // ============================================================
    // Search & Filter
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public PagedResponse<DonationResponse> searchDonations(Long ngoId, DonationSearchRequest request) {

        getNgoEntity(ngoId);

        Sort.Direction direction = "ASC".equalsIgnoreCase(request.getSortDir())
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;

        Pageable pageable = PageRequest.of(
                Math.max(request.getPage(), 0),
                request.getSize() > 0 ? request.getSize() : 20,
                Sort.by(direction, request.getSortBy() != null ? request.getSortBy() : "donationDate"));

        Page<Donation> page = donationRepository.findAll(
                DonationSpecification.build(ngoId, request), pageable);

        return PagedResponse.from(page.map(donationMapper::toResponse));
    }

    private String generateReceiptNumber() {

        String prefix = "RCT-" + LocalDate.now().getYear() + "-";
        long sequence = donationReceiptRepository.countByReceiptNumberStartingWith(prefix) + 1;
        String candidate;

        do {
            candidate = prefix + String.format("%06d", sequence);
            sequence++;
        } while (donationReceiptRepository.existsByReceiptNumber(candidate));

        return candidate;
    }

    private String generate80GReceiptNumber() {

        String prefix = "80G-" + LocalDate.now().getYear() + "-";
        long sequence = donation80GReceiptRepository.countByReceiptNumberStartingWith(prefix) + 1;
        String candidate;

        do {
            candidate = prefix + String.format("%06d", sequence);
            sequence++;
        } while (donation80GReceiptRepository.existsByReceiptNumber(candidate));

        return candidate;
    }

    private String generateCertificateNumber() {

        String prefix = "CERT-" + LocalDate.now().getYear() + "-";
        long sequence = donationCertificateRepository.countByCertificateNumberStartingWith(prefix) + 1;
        String candidate;

        do {
            candidate = prefix + String.format("%06d", sequence);
            sequence++;
        } while (donationCertificateRepository.existsByCertificateNumber(candidate));

        return candidate;
    }

    // ============================================================
    // Donation Receipt
    // ============================================================

    @Override
    public DonationReceiptResponse generateReceipt(Long ngoId, Long donationId) {

        Ngo ngo = getNgoEntity(ngoId);
        Donation donation = getDonationEntity(ngoId, donationId);

        DonationReceipt receipt = donation.getReceipt();
        boolean isNew = receipt == null;
        String receiptNumber = isNew ? generateReceiptNumber() : receipt.getReceiptNumber();
        LocalDate issueDate = isNew ? LocalDate.now() : receipt.getIssueDate();

        byte[] pdfBytes = pdfGenerator.generateReceiptPdf(ngo, donation, receiptNumber, issueDate);
        String filePath = fileStorageService.store(ngoId, "receipts", receiptNumber + ".pdf", pdfBytes);

        if (isNew) {
            receipt = DonationReceipt.builder()
                    .receiptNumber(receiptNumber)
                    .issueDate(issueDate)
                    .filePath(filePath)
                    .donation(donation)
                    .build();
        } else {
            receipt.setFilePath(filePath);
        }

        receipt = donationReceiptRepository.save(receipt);
        donation.setReceipt(receipt);

        return donationReceiptMapper.toResponse(receipt);
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] downloadReceipt(Long ngoId, Long donationId) {

        getNgoEntity(ngoId);
        Donation donation = getDonationEntity(ngoId, donationId);
        DonationReceipt receipt = donation.getReceipt();

        if (receipt == null) {
            throw new ResourceNotFoundException("Receipt has not been generated for this donation yet.");
        }

        return fileStorageService.read(receipt.getFilePath());
    }

    @Override
    public void emailReceipt(Long ngoId, Long donationId) {

        getNgoEntity(ngoId);
        Donation donation = getDonationEntity(ngoId, donationId);
        DonationReceipt receipt = donation.getReceipt();

        if (receipt == null) {
            throw new ResourceNotFoundException("Receipt has not been generated for this donation yet.");
        }

        byte[] pdfBytes = fileStorageService.read(receipt.getFilePath());

        mailService.sendPdfAttachment(
                donation.getEmail(),
                "Your Donation Receipt - " + donation.getDonationNumber(),
                "Dear " + (donation.isAnonymous() ? "Donor" : donation.getDonorName())
                        + ",\n\nThank you for your generous donation. Please find your receipt attached.\n\nRegards.",
                receipt.getReceiptNumber() + ".pdf",
                pdfBytes);

        receipt.setEmailedAt(java.time.LocalDateTime.now());
        donationReceiptRepository.save(receipt);
    }

    // ============================================================
    // 80G Receipt
    // ============================================================

    @Override
    public Donation80GReceiptResponse generate80GReceipt(Long ngoId, Long donationId) {

        Ngo ngo = getNgoEntity(ngoId);
        Donation donation = getDonationEntity(ngoId, donationId);

        NgoTaxDetails taxDetails = taxDetailsRepository.findByNgoId(ngoId)
                .orElseThrow(() -> new BusinessRuleViolationException(
                        "NGO tax details (PAN) must be completed before generating an 80G receipt."));

        NgoTaxExemption taxExemption = taxExemptionRepository.findByNgoId(ngoId)
                .orElseThrow(() -> new BusinessRuleViolationException(
                        "NGO 80G registration must be completed before generating an 80G receipt."));

        if (taxExemption.getRegistration80G() == null || taxExemption.getRegistration80G().isBlank()) {
            throw new BusinessRuleViolationException(
                    "NGO 80G registration number is not set; complete tax exemption details first.");
        }

        Donation80GReceipt receipt = donation.getTaxExemptionReceipt();
        boolean isNew = receipt == null;
        String receiptNumber = isNew ? generate80GReceiptNumber() : receipt.getReceiptNumber();
        LocalDate issueDate = isNew ? LocalDate.now() : receipt.getIssueDate();

        byte[] pdfBytes = pdfGenerator.generate80GReceiptPdf(
                ngo, donation, receiptNumber, issueDate,
                donation.getPanNumber(), taxDetails.getPanNumber(), taxExemption.getRegistration80G());

        String filePath = fileStorageService.store(ngoId, "tax-exemption-receipts", receiptNumber + ".pdf", pdfBytes);

        if (isNew) {
            receipt = Donation80GReceipt.builder()
                    .receiptNumber(receiptNumber)
                    .donorPan(donation.getPanNumber())
                    .organizationPan(taxDetails.getPanNumber())
                    .registration80GNumber(taxExemption.getRegistration80G())
                    .issueDate(issueDate)
                    .filePath(filePath)
                    .donation(donation)
                    .build();
        } else {
            receipt.setFilePath(filePath);
            receipt.setDonorPan(donation.getPanNumber());
            receipt.setOrganizationPan(taxDetails.getPanNumber());
            receipt.setRegistration80GNumber(taxExemption.getRegistration80G());
        }

        receipt = donation80GReceiptRepository.save(receipt);
        donation.setTaxExemptionReceipt(receipt);

        return donation80GReceiptMapper.toResponse(receipt);
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] download80GReceipt(Long ngoId, Long donationId) {

        getNgoEntity(ngoId);
        Donation donation = getDonationEntity(ngoId, donationId);
        Donation80GReceipt receipt = donation.getTaxExemptionReceipt();

        if (receipt == null) {
            throw new ResourceNotFoundException("80G receipt has not been generated for this donation yet.");
        }

        return fileStorageService.read(receipt.getFilePath());
    }

    @Override
    public void email80GReceipt(Long ngoId, Long donationId) {

        getNgoEntity(ngoId);
        Donation donation = getDonationEntity(ngoId, donationId);
        Donation80GReceipt receipt = donation.getTaxExemptionReceipt();

        if (receipt == null) {
            throw new ResourceNotFoundException("80G receipt has not been generated for this donation yet.");
        }

        byte[] pdfBytes = fileStorageService.read(receipt.getFilePath());

        mailService.sendPdfAttachment(
                donation.getEmail(),
                "Your 80G Tax Exemption Receipt - " + donation.getDonationNumber(),
                "Dear " + (donation.isAnonymous() ? "Donor" : donation.getDonorName())
                        + ",\n\nPlease find attached your 80G tax exemption receipt for your donation.\n\nRegards.",
                receipt.getReceiptNumber() + ".pdf",
                pdfBytes);

        receipt.setEmailedAt(java.time.LocalDateTime.now());
        donation80GReceiptRepository.save(receipt);
    }

    // ============================================================
    // Donation Certificate
    // ============================================================

    @Override
    public DonationCertificateResponse generateCertificate(Long ngoId, Long donationId) {

        Ngo ngo = getNgoEntity(ngoId);
        Donation donation = getDonationEntity(ngoId, donationId);

        DonationCertificate certificate = donation.getCertificate();
        boolean isNew = certificate == null;
        String certificateNumber = isNew ? generateCertificateNumber() : certificate.getCertificateNumber();
        LocalDate issueDate = isNew ? LocalDate.now() : certificate.getIssueDate();

        byte[] pdfBytes = pdfGenerator.generateCertificatePdf(ngo, donation, certificateNumber, issueDate);
        String filePath = fileStorageService.store(ngoId, "certificates", certificateNumber + ".pdf", pdfBytes);

        if (isNew) {
            certificate = DonationCertificate.builder()
                    .certificateNumber(certificateNumber)
                    .issueDate(issueDate)
                    .filePath(filePath)
                    .donation(donation)
                    .build();
        } else {
            certificate.setFilePath(filePath);
        }

        certificate = donationCertificateRepository.save(certificate);
        donation.setCertificate(certificate);

        return donationCertificateMapper.toResponse(certificate);
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] downloadCertificate(Long ngoId, Long donationId) {

        getNgoEntity(ngoId);
        Donation donation = getDonationEntity(ngoId, donationId);
        DonationCertificate certificate = donation.getCertificate();

        if (certificate == null) {
            throw new ResourceNotFoundException("Certificate has not been generated for this donation yet.");
        }

        return fileStorageService.read(certificate.getFilePath());
    }

    @Override
    public void emailCertificate(Long ngoId, Long donationId) {

        getNgoEntity(ngoId);
        Donation donation = getDonationEntity(ngoId, donationId);
        DonationCertificate certificate = donation.getCertificate();

        if (certificate == null) {
            throw new ResourceNotFoundException("Certificate has not been generated for this donation yet.");
        }

        byte[] pdfBytes = fileStorageService.read(certificate.getFilePath());

        mailService.sendPdfAttachment(
                donation.getEmail(),
                "Your Donation Certificate - " + donation.getDonationNumber(),
                "Dear " + (donation.isAnonymous() ? "Donor" : donation.getDonorName())
                        + ",\n\nThank you again for your generous contribution. Please find your certificate of appreciation attached.\n\nRegards.",
                certificate.getCertificateNumber() + ".pdf",
                pdfBytes);

        certificate.setEmailedAt(java.time.LocalDateTime.now());
        donationCertificateRepository.save(certificate);
    }

    // ============================================================
    // Recurring Donations
    // ============================================================

    @Override
    public RecurringScheduleResponse createRecurringSchedule(Long ngoId, CreateRecurringScheduleRequest request) {

        Ngo ngo = getNgoEntity(ngoId);

        if (request.getCategory() == DonationCategory.CUSTOM
                && (request.getCustomCategoryName() == null || request.getCustomCategoryName().isBlank())) {
            throw new BusinessRuleViolationException(
                    "Custom category name is required when category is CUSTOM.");
        }

        if (request.getEndDate() != null && !request.getEndDate().isAfter(request.getStartDate())) {
            throw new BusinessRuleViolationException("End date must be after the start date.");
        }

        DonationRecurringSchedule schedule = recurringScheduleMapper.toEntity(request);
        if (request.getCampaignId() != null) {
            Campaign campaign = campaignRepository.findById(request.getCampaignId())
                    .orElseThrow(() ->
                            ResourceNotFoundException.forEntity(
                                    "Campaign",
                                    request.getCampaignId()));

            schedule.setCampaign(campaign);
        }
        schedule.setNgo(ngo);
        schedule.setNextDueDate(request.getStartDate());
        schedule.setStatus(RecurringStatus.ACTIVE);

        schedule = recurringScheduleRepository.save(schedule);

        return recurringScheduleMapper.toResponse(schedule);
    }

    @Override
    public RecurringScheduleResponse updateRecurringSchedule(Long ngoId, Long scheduleId, UpdateRecurringScheduleRequest request) {

        getNgoEntity(ngoId);

        DonationRecurringSchedule schedule = getRecurringScheduleEntity(ngoId, scheduleId);

        recurringScheduleMapper.updateEntity(request, schedule);
        if (request.getCampaignId() != null) {
            Campaign campaign = campaignRepository.findById(request.getCampaignId())
                    .orElseThrow(() ->
                            ResourceNotFoundException.forEntity(
                                    "Campaign",
                                    request.getCampaignId()));

            schedule.setCampaign(campaign);
        } else {
            schedule.setCampaign(null);
        }
        schedule = recurringScheduleRepository.save(schedule);

        return recurringScheduleMapper.toResponse(schedule);
    }

    @Override
    @Transactional(readOnly = true)
    public RecurringScheduleResponse getRecurringSchedule(Long ngoId, Long scheduleId) {

        getNgoEntity(ngoId);

        return recurringScheduleMapper.toResponse(getRecurringScheduleEntity(ngoId, scheduleId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RecurringScheduleResponse> getAllRecurringSchedules(Long ngoId) {

        getNgoEntity(ngoId);

        return recurringScheduleRepository.findByNgoIdAndDeletedFalse(ngoId)
                .stream()
                .map(recurringScheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteRecurringSchedule(Long ngoId, Long scheduleId) {

        getNgoEntity(ngoId);

        DonationRecurringSchedule schedule = getRecurringScheduleEntity(ngoId, scheduleId);
        schedule.setStatus(RecurringStatus.CANCELLED);
        schedule.setDeleted(true);

        recurringScheduleRepository.save(schedule);
    }

    @Override
    public RecurringScheduleResponse pauseRecurringSchedule(Long ngoId, Long scheduleId) {

        getNgoEntity(ngoId);

        DonationRecurringSchedule schedule = getRecurringScheduleEntity(ngoId, scheduleId);

        if (schedule.getStatus() != RecurringStatus.ACTIVE) {
            throw new BusinessRuleViolationException("Only an active schedule can be paused.");
        }

        schedule.setStatus(RecurringStatus.PAUSED);
        schedule = recurringScheduleRepository.save(schedule);

        return recurringScheduleMapper.toResponse(schedule);
    }

    @Override
    public RecurringScheduleResponse resumeRecurringSchedule(Long ngoId, Long scheduleId) {

        getNgoEntity(ngoId);

        DonationRecurringSchedule schedule = getRecurringScheduleEntity(ngoId, scheduleId);

        if (schedule.getStatus() != RecurringStatus.PAUSED) {
            throw new BusinessRuleViolationException("Only a paused schedule can be resumed.");
        }

        schedule.setStatus(RecurringStatus.ACTIVE);
        schedule = recurringScheduleRepository.save(schedule);

        return recurringScheduleMapper.toResponse(schedule);
    }

    @Override
    public RecurringScheduleResponse cancelRecurringSchedule(Long ngoId, Long scheduleId) {

        getNgoEntity(ngoId);

        DonationRecurringSchedule schedule = getRecurringScheduleEntity(ngoId, scheduleId);
        schedule.setStatus(RecurringStatus.CANCELLED);
        schedule = recurringScheduleRepository.save(schedule);

        return recurringScheduleMapper.toResponse(schedule);
    }

    @Override
    public int processDueRecurringSchedules() {

        List<DonationRecurringSchedule> dueSchedules = recurringScheduleRepository
                .findByStatusAndNextDueDateLessThanEqualAndDeletedFalse(RecurringStatus.ACTIVE, LocalDate.now());

        int generatedCount = 0;

        for (DonationRecurringSchedule schedule : dueSchedules) {
            generateDonationFromSchedule(schedule);
            advanceScheduleAfterFiring(schedule);
            generatedCount++;
        }

        return generatedCount;
    }

    /**
     * Builds and saves the {@link Donation} (plus its online/offline
     * child record) for one firing of a recurring schedule. Unlike
     * {@link #createDonation}, this bypasses {@code CreateDonationRequest}
     * entirely since there's no incoming HTTP request to validate — the
     * schedule itself is already-validated data.
     *
     * <p>The generated donation always starts {@code PENDING}, even for
     * offline modes (which otherwise default to {@code SUCCESS} on
     * manual entry): nothing has actually been collected or charged yet
     * for an auto-fired schedule, so it's left for the gateway
     * (online) or NGO staff (offline) to confirm.</p>
     */
    private void generateDonationFromSchedule(DonationRecurringSchedule schedule) {

        Donation donation = Donation.builder()
                .donationDate(schedule.getNextDueDate())
                .donorName(schedule.getDonorName())
                .donorType(schedule.getDonorType())
                .email(schedule.getEmail())
                .phone(schedule.getPhone())
                .panNumber(schedule.getPanNumber())
                .amount(schedule.getAmount())
                .currency(schedule.getCurrency())
                .purpose(schedule.getPurpose())
                .campaign(schedule.getCampaign())
                .category(schedule.getCategory())
                .customCategoryName(schedule.getCustomCategoryName())
                .donationType(isOnlineMode(schedule.getMode()) ? DonationType.ONLINE : DonationType.OFFLINE)
                .mode(schedule.getMode())
                .status(DonationStatus.PENDING)
                .anonymous(false)
                .notes("Auto-generated by recurring schedule #" + schedule.getId() + ".")
                .build();

        donation.setNgo(schedule.getNgo());
        donation.setRecurringSchedule(schedule);
        donation.setDonationNumber(generateDonationNumber());

        donation = donationRepository.save(donation);

        if (donation.getDonationType() == DonationType.ONLINE) {

            DonationOnlinePayment onlinePayment = DonationOnlinePayment.builder()
                    .gateway(schedule.getMode())
                    .paymentStatus(DonationStatus.PENDING)
                    .donation(donation)
                    .build();

            onlinePaymentRepository.save(onlinePayment);

        } else {

            DonationOfflineCollection offlineCollection = DonationOfflineCollection.builder()
                    .collectionDate(schedule.getNextDueDate())
                    .collectorName("System (Recurring Schedule)")
                    .remarks("Auto-generated by the recurring schedule; awaiting manual collection confirmation.")
                    .donation(donation)
                    .build();

            offlineCollectionRepository.save(offlineCollection);
        }
    }

    private boolean isOnlineMode(DonationMode mode) {
        return mode == DonationMode.RAZORPAY || mode == DonationMode.STRIPE;
    }

    private void advanceScheduleAfterFiring(DonationRecurringSchedule schedule) {

        LocalDate nextDate = advanceDate(schedule.getNextDueDate(), schedule.getFrequency());

        if (schedule.getEndDate() != null && nextDate.isAfter(schedule.getEndDate())) {
            schedule.setStatus(RecurringStatus.CANCELLED);
        } else {
            schedule.setNextDueDate(nextDate);
        }

        recurringScheduleRepository.save(schedule);
    }

    private LocalDate advanceDate(LocalDate date, RecurringFrequency frequency) {

        return switch (frequency) {
            case WEEKLY -> date.plusWeeks(1);
            case MONTHLY -> date.plusMonths(1);
            case QUARTERLY -> date.plusMonths(3);
            case HALF_YEARLY -> date.plusMonths(6);
            case YEARLY -> date.plusYears(1);
        };
    }

    // ============================================================
    // Payment Gateway
    // ============================================================

    @Override
    public PaymentOrderResponse createPaymentOrder(Long ngoId, Long donationId) {

        getNgoEntity(ngoId);

        Donation donation = getDonationEntity(ngoId, donationId);

        if (donation.getDonationType() != DonationType.ONLINE) {
            throw new BusinessRuleViolationException("Payment orders can only be created for online donations.");
        }

        if (donation.getStatus() != DonationStatus.PENDING) {
            throw new BusinessRuleViolationException(
                    "A payment order can only be created for a donation that is still pending.");
        }

        DonationOnlinePayment onlinePayment = donation.getOnlinePayment();

        if (onlinePayment == null) {
            throw new ResourceNotFoundException("This donation has no online payment record to attach an order to.");
        }

        PaymentOrderResponse.PaymentOrderResponseBuilder responseBuilder = PaymentOrderResponse.builder()
                .gateway(donation.getMode())
                .amount(donation.getAmount())
                .currency(donation.getCurrency());

        if (donation.getMode() == DonationMode.RAZORPAY) {

            GatewayOrderResult result = razorpayGatewayService.createOrder(
                    donation.getAmount(), donation.getCurrency(), donation.getDonationNumber());

            onlinePayment.setGatewayOrderId(result.getOrderOrIntentId());
            onlinePaymentRepository.save(onlinePayment);

            responseBuilder.orderId(result.getOrderOrIntentId())
                    .publicKeyId(razorpayGatewayService.getPublicKeyId());

        } else if (donation.getMode() == DonationMode.STRIPE) {

            GatewayOrderResult result = stripeGatewayService.createPaymentIntent(
                    donation.getAmount(), donation.getCurrency(), donation.getDonationNumber());

            onlinePayment.setGatewayOrderId(result.getOrderOrIntentId());
            onlinePaymentRepository.save(onlinePayment);

            responseBuilder.orderId(result.getOrderOrIntentId())
                    .clientSecret(result.getClientSecret());

        } else {
            throw new BusinessRuleViolationException("Unsupported online payment gateway: " + donation.getMode());
        }

        return responseBuilder.build();
    }

    @Override
    public DonationResponse verifyRazorpayPayment(Long ngoId, Long donationId, VerifyRazorpayPaymentRequest request) {

        getNgoEntity(ngoId);

        Donation donation = getDonationEntity(ngoId, donationId);

        if (donation.getMode() != DonationMode.RAZORPAY) {
            throw new BusinessRuleViolationException("This donation is not a Razorpay donation.");
        }

        DonationOnlinePayment onlinePayment = donation.getOnlinePayment();

        if (onlinePayment == null) {
            throw new ResourceNotFoundException("Payment order has not been created for this donation yet.");
        }

        boolean valid = razorpayGatewayService.verifyPaymentSignature(
                request.getRazorpayOrderId(), request.getRazorpayPaymentId(), request.getRazorpaySignature());

        if (!valid) {

            onlinePayment.setPaymentStatus(DonationStatus.FAILED);
            onlinePayment.setFailureReason("Razorpay signature verification failed.");
            onlinePaymentRepository.save(onlinePayment);

            donation.setStatus(DonationStatus.FAILED);
            donationRepository.save(donation);

            throw new BusinessRuleViolationException("Payment verification failed.");
        }

        onlinePayment.setTransactionId(request.getRazorpayPaymentId());
        onlinePayment.setGatewayReference(request.getRazorpaySignature());
        onlinePayment.setPaymentStatus(DonationStatus.SUCCESS);
        onlinePayment.setPaymentDate(LocalDateTime.now());
        onlinePaymentRepository.save(onlinePayment);

        donation.setStatus(DonationStatus.SUCCESS);
        donation = donationRepository.save(donation);

        return donationMapper.toResponse(donation);
    }

    @Override
    public DonationResponse verifyStripePayment(Long ngoId, Long donationId, VerifyStripePaymentRequest request) {

        getNgoEntity(ngoId);

        Donation donation = getDonationEntity(ngoId, donationId);

        if (donation.getMode() != DonationMode.STRIPE) {
            throw new BusinessRuleViolationException("This donation is not a Stripe donation.");
        }

        DonationOnlinePayment onlinePayment = donation.getOnlinePayment();

        if (onlinePayment == null) {
            throw new ResourceNotFoundException("Payment intent has not been created for this donation yet.");
        }

        boolean succeeded = stripeGatewayService.isPaymentIntentSucceeded(request.getPaymentIntentId());

        if (!succeeded) {

            onlinePayment.setPaymentStatus(DonationStatus.FAILED);
            onlinePayment.setFailureReason("Stripe payment intent did not succeed.");
            onlinePaymentRepository.save(onlinePayment);

            donation.setStatus(DonationStatus.FAILED);
            donationRepository.save(donation);

            throw new BusinessRuleViolationException("Payment verification failed.");
        }

        onlinePayment.setTransactionId(request.getPaymentIntentId());
        onlinePayment.setPaymentStatus(DonationStatus.SUCCESS);
        onlinePayment.setPaymentDate(LocalDateTime.now());
        onlinePaymentRepository.save(onlinePayment);

        donation.setStatus(DonationStatus.SUCCESS);
        donation = donationRepository.save(donation);

        return donationMapper.toResponse(donation);
    }

    @Override
    public void handleRazorpayWebhook(String payload, String signature) {

        if (!razorpayGatewayService.verifyWebhookSignature(payload, signature)) {
            throw new BusinessRuleViolationException("Invalid Razorpay webhook signature.");
        }

        JSONObject json = new JSONObject(payload);
        String event = json.optString("event", "");

        JSONObject paymentEntity = json.optJSONObject("payload") != null
                ? json.getJSONObject("payload").optJSONObject("payment")
                : null;
        paymentEntity = paymentEntity != null ? paymentEntity.optJSONObject("entity") : null;

        if (paymentEntity == null) {
            return;
        }

        String orderId = paymentEntity.optString("order_id", null);
        String paymentId = paymentEntity.optString("id", null);

        if (orderId == null) {
            return;
        }

        onlinePaymentRepository.findByGatewayOrderId(orderId).ifPresent(onlinePayment -> {

            Donation donation = onlinePayment.getDonation();

            if ("payment.captured".equals(event)) {

                onlinePayment.setTransactionId(paymentId);
                onlinePayment.setPaymentStatus(DonationStatus.SUCCESS);
                onlinePayment.setPaymentDate(LocalDateTime.now());
                donation.setStatus(DonationStatus.SUCCESS);

            } else if ("payment.failed".equals(event)) {

                onlinePayment.setTransactionId(paymentId);
                onlinePayment.setPaymentStatus(DonationStatus.FAILED);
                onlinePayment.setFailureReason("Reported failed by Razorpay webhook.");
                donation.setStatus(DonationStatus.FAILED);
            }

            onlinePaymentRepository.save(onlinePayment);
            donationRepository.save(donation);
        });
    }

    @Override
    public void handleStripeWebhook(String payload, String signature) {

        com.stripe.model.Event event = stripeGatewayService.constructWebhookEvent(payload, signature);

        if (event == null) {
            throw new BusinessRuleViolationException("Invalid Stripe webhook signature.");
        }

        String type = event.getType();

        if (!"payment_intent.succeeded".equals(type) && !"payment_intent.payment_failed".equals(type)) {
            return;
        }

        event.getDataObjectDeserializer().getObject().ifPresent(stripeObject -> {

            if (!(stripeObject instanceof com.stripe.model.PaymentIntent intent)) {
                return;
            }

            onlinePaymentRepository.findByGatewayOrderId(intent.getId()).ifPresent(onlinePayment -> {

                Donation donation = onlinePayment.getDonation();

                if ("payment_intent.succeeded".equals(type)) {

                    onlinePayment.setTransactionId(intent.getId());
                    onlinePayment.setPaymentStatus(DonationStatus.SUCCESS);
                    onlinePayment.setPaymentDate(LocalDateTime.now());
                    donation.setStatus(DonationStatus.SUCCESS);

                } else {

                    onlinePayment.setPaymentStatus(DonationStatus.FAILED);
                    onlinePayment.setFailureReason("Reported failed by Stripe webhook.");
                    donation.setStatus(DonationStatus.FAILED);
                }

                onlinePaymentRepository.save(onlinePayment);
                donationRepository.save(donation);
            });
        });
    }

    // ============================================================
    // Dashboard Statistics
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public DashboardStatsResponse getDashboardStats(Long ngoId) {

        getNgoEntity(ngoId);

        LocalDate today = LocalDate.now();
        LocalDate monthStart = today.withDayOfMonth(1);
        LocalDate yearStart = today.withDayOfYear(1);
        LocalDate trendsFrom = today.minusMonths(11).withDayOfMonth(1);

        long totalCount = donationRepository.countByNgoIdAndDeletedFalse(ngoId);
        BigDecimal totalAmount = donationRepository.sumAmountByNgoAndStatus(ngoId, DonationStatus.SUCCESS);

        long todaysCount = donationRepository.countByNgoStatusAndDateRange(ngoId, DonationStatus.SUCCESS, today, today);
        BigDecimal todaysAmount = donationRepository.sumAmountByNgoStatusAndDateRange(ngoId, DonationStatus.SUCCESS, today, today);

        long monthlyCount = donationRepository.countByNgoStatusAndDateRange(ngoId, DonationStatus.SUCCESS, monthStart, today);
        BigDecimal monthlyAmount = donationRepository.sumAmountByNgoStatusAndDateRange(ngoId, DonationStatus.SUCCESS, monthStart, today);

        long yearlyCount = donationRepository.countByNgoStatusAndDateRange(ngoId, DonationStatus.SUCCESS, yearStart, today);
        BigDecimal yearlyAmount = donationRepository.sumAmountByNgoStatusAndDateRange(ngoId, DonationStatus.SUCCESS, yearStart, today);

        long pendingCount = donationRepository.countByNgoIdAndStatusAndDeletedFalse(ngoId, DonationStatus.PENDING);
        long failedCount = donationRepository.countByNgoIdAndStatusAndDeletedFalse(ngoId, DonationStatus.FAILED);

        long cashCount = donationRepository.countByNgoIdAndModeAndDeletedFalse(ngoId, DonationMode.CASH);
        long onlineCount = donationRepository.countByNgoIdAndDonationTypeAndDeletedFalse(ngoId, DonationType.ONLINE);

        long activeRecurringCount = recurringScheduleRepository.findByNgoIdAndDeletedFalse(ngoId).stream()
                .filter(schedule -> schedule.getStatus() == RecurringStatus.ACTIVE)
                .count();

        long donationsFromRecurringCount = donationRepository
                .countByNgoIdAndRecurringScheduleIsNotNullAndDeletedFalse(ngoId);

        List<TopDonorSummary> topDonors = donationRepository
                .findTopDonors(ngoId, DonationStatus.SUCCESS, PageRequest.of(0, 10))
                .stream()
                .map(row -> TopDonorSummary.builder()
                        .donorName((String) row[0])
                        .totalAmount((BigDecimal) row[1])
                        .donationCount(((Number) row[2]).longValue())
                        .build())
                .collect(Collectors.toList());

        List<DonationTrendPoint> trends = donationRepository
                .findMonthlyTrends(ngoId, DonationStatus.SUCCESS.name(), trendsFrom)
                .stream()
                .map(row -> DonationTrendPoint.builder()
                        .period((String) row[0])
                        .totalAmount((BigDecimal) row[1])
                        .donationCount(((Number) row[2]).longValue())
                        .build())
                .collect(Collectors.toList());

        return DashboardStatsResponse.builder()
                .totalDonationsCount(totalCount)
                .totalAmountRaised(totalAmount)
                .todaysDonationsCount(todaysCount)
                .todaysAmount(todaysAmount)
                .monthlyDonationsCount(monthlyCount)
                .monthlyAmount(monthlyAmount)
                .yearlyDonationsCount(yearlyCount)
                .yearlyAmount(yearlyAmount)
                .pendingDonationsCount(pendingCount)
                .failedDonationsCount(failedCount)
                .cashDonationsCount(cashCount)
                .onlineDonationsCount(onlineCount)
                .activeRecurringSchedulesCount(activeRecurringCount)
                .donationsFromRecurringCount(donationsFromRecurringCount)
                .topDonors(topDonors)
                .donationTrends(trends)
                .build();
    }

    // ============================================================
    // Reports
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public DonationReportResponse generateReport(Long ngoId, DonationReportRequest request) {

        getNgoEntity(ngoId);

        if (request.getToDate().isBefore(request.getFromDate())) {
            throw new BusinessRuleViolationException("'to' date cannot be before 'from' date.");
        }

        List<Object[]> rawRows = switch (request.getReportType()) {
            case DAILY -> donationRepository.findDailyReport(
                    ngoId, DonationStatus.SUCCESS, request.getFromDate(), request.getToDate());
            case MONTHLY -> donationRepository.findMonthlyReport(
                    ngoId, DonationStatus.SUCCESS.name(), request.getFromDate(), request.getToDate());
            case YEARLY -> donationRepository.findYearlyReport(
                    ngoId, DonationStatus.SUCCESS.name(), request.getFromDate(), request.getToDate());
            case MODE_WISE -> donationRepository.findModeWiseReport(
                    ngoId, DonationStatus.SUCCESS, request.getFromDate(), request.getToDate());
            case CATEGORY_WISE -> donationRepository.findCategoryWiseReport(
                    ngoId, DonationStatus.SUCCESS, request.getFromDate(), request.getToDate());
            case CAMPAIGN_WISE -> donationRepository.findCampaignWiseReport(
                    ngoId, DonationStatus.SUCCESS, request.getFromDate(), request.getToDate());
            case DONOR_WISE -> donationRepository.findDonorWiseReport(
                    ngoId, DonationStatus.SUCCESS, request.getFromDate(), request.getToDate());
        };

        List<ReportRow> rows = rawRows.stream()
                .map(row -> ReportRow.builder()
                        .label(String.valueOf(row[0]))
                        .totalAmount(toBigDecimal(row[1]))
                        .donationCount(toLong(row[2]))
                        .build())
                .collect(Collectors.toList());

        BigDecimal grandTotalAmount = rows.stream()
                .map(ReportRow::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long grandTotalCount = rows.stream().mapToLong(ReportRow::getDonationCount).sum();

        return DonationReportResponse.builder()
                .reportType(request.getReportType())
                .fromDate(request.getFromDate())
                .toDate(request.getToDate())
                .rows(rows)
                .grandTotalAmount(grandTotalAmount)
                .grandTotalCount(grandTotalCount)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] exportReport(Long ngoId, DonationReportRequest request, ExportFormat format) {

        DonationReportResponse report = generateReport(ngoId, request);

        return switch (format) {
            case EXCEL -> reportExporter.exportToExcel(report);
            case CSV -> reportExporter.exportToCsv(report);
            case PDF -> reportExporter.exportToPdf(report);
        };
    }
}
