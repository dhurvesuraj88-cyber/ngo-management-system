package com.ngo.donation.service;

import java.util.List;

import com.ngo.donation.dto.request.CreateDonationRequest;
import com.ngo.donation.dto.request.CreateRecurringScheduleRequest;
import com.ngo.donation.dto.request.DonationSearchRequest;
import com.ngo.donation.dto.request.UpdateDonationRequest;
import com.ngo.donation.dto.request.UpdateRecurringScheduleRequest;
import com.ngo.donation.dto.request.VerifyRazorpayPaymentRequest;
import com.ngo.donation.dto.request.VerifyStripePaymentRequest;
import com.ngo.donation.dto.response.Donation80GReceiptResponse;
import com.ngo.donation.dto.response.DonationCertificateResponse;
import com.ngo.donation.dto.response.DonationReceiptResponse;
import com.ngo.donation.dto.response.DonationResponse;
import com.ngo.donation.dto.response.PagedResponse;
import com.ngo.donation.dto.response.PaymentOrderResponse;
import com.ngo.donation.dto.response.RecurringScheduleResponse;
import com.ngo.donation.dto.request.DonationReportRequest;
import com.ngo.donation.dto.response.DashboardStatsResponse;
import com.ngo.donation.dto.response.DonationReportResponse;
import com.ngo.donation.entity.enums.ExportFormat;

public interface DonationService {

    // ==========================
    // Donation CRUD
    // ==========================

    DonationResponse createDonation(Long ngoId, CreateDonationRequest request);

    DonationResponse updateDonation(Long ngoId, Long donationId, UpdateDonationRequest request);

    DonationResponse getDonation(Long ngoId, Long donationId);

    List<DonationResponse> getAllDonations(Long ngoId);

    void deleteDonation(Long ngoId, Long donationId);

    // ==========================
    // Search & Filter
    // ==========================

    PagedResponse<DonationResponse> searchDonations(Long ngoId, DonationSearchRequest request);

    // ==========================
    // Donation Receipt
    // ==========================

    DonationReceiptResponse generateReceipt(Long ngoId, Long donationId);

    byte[] downloadReceipt(Long ngoId, Long donationId);

    void emailReceipt(Long ngoId, Long donationId);

    // ==========================
    // 80G Receipt
    // ==========================

    Donation80GReceiptResponse generate80GReceipt(Long ngoId, Long donationId);

    byte[] download80GReceipt(Long ngoId, Long donationId);

    void email80GReceipt(Long ngoId, Long donationId);

    // ==========================
    // Donation Certificate
    // ==========================

    DonationCertificateResponse generateCertificate(Long ngoId, Long donationId);

    byte[] downloadCertificate(Long ngoId, Long donationId);

    void emailCertificate(Long ngoId, Long donationId);

    // ==========================
    // Recurring Donations
    // ==========================

    RecurringScheduleResponse createRecurringSchedule(Long ngoId, CreateRecurringScheduleRequest request);

    RecurringScheduleResponse updateRecurringSchedule(Long ngoId, Long scheduleId, UpdateRecurringScheduleRequest request);

    RecurringScheduleResponse getRecurringSchedule(Long ngoId, Long scheduleId);

    List<RecurringScheduleResponse> getAllRecurringSchedules(Long ngoId);

    void deleteRecurringSchedule(Long ngoId, Long scheduleId);

    RecurringScheduleResponse pauseRecurringSchedule(Long ngoId, Long scheduleId);

    RecurringScheduleResponse resumeRecurringSchedule(Long ngoId, Long scheduleId);

    RecurringScheduleResponse cancelRecurringSchedule(Long ngoId, Long scheduleId);

    /**
     * Generates a {@code Donation} for every {@code ACTIVE} schedule whose
     * {@code nextDueDate} has arrived, then advances each schedule's
     * {@code nextDueDate} by its frequency (cancelling it instead if that
     * would pass its {@code endDate}). Invoked by
     * {@code RecurringDonationScheduler}'s daily cron job; exposed on the
     * service (rather than kept private to the scheduler) so it can also
     * be triggered on demand via a manual "run now" endpoint.
     */
    int processDueRecurringSchedules();

    // ==========================
    // Payment Gateway
    // ==========================

    PaymentOrderResponse createPaymentOrder(Long ngoId, Long donationId);

    DonationResponse verifyRazorpayPayment(Long ngoId, Long donationId, VerifyRazorpayPaymentRequest request);

    DonationResponse verifyStripePayment(Long ngoId, Long donationId, VerifyStripePaymentRequest request);

    void handleRazorpayWebhook(String payload, String signature);

    void handleStripeWebhook(String payload, String signature);

    // ==========================
    // Dashboard Statistics
    // ==========================

    DashboardStatsResponse getDashboardStats(Long ngoId);

    // ==========================
    // Reports
    // ==========================

    DonationReportResponse generateReport(Long ngoId, DonationReportRequest request);

    byte[] exportReport(Long ngoId, DonationReportRequest request, ExportFormat format);
}
