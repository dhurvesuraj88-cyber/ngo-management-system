package com.ngo.donation.controller;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.donation.dto.response.Donation80GReceiptResponse;
import com.ngo.donation.dto.response.DonationCertificateResponse;
import com.ngo.donation.dto.response.DonationReceiptResponse;
import com.ngo.donation.service.DonationService;

import lombok.RequiredArgsConstructor;

/**
 * Generation, download, and email delivery for the three donation
 * documents (receipt, 80G tax exemption receipt, certificate).
 * Kept as its own controller — separate from {@link DonationController} —
 * since these endpoints are about documents derived from a donation
 * rather than the donation record itself.
 */
@RestController
@RequestMapping("/api/ngos/{ngoId}/donations/{donationId}")
@RequiredArgsConstructor
public class DonationDocumentController {

    private final DonationService donationService;

    private ResponseEntity<byte[]> pdfResponse(byte[] content, String fileName) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(
                ContentDisposition.attachment().filename(fileName).build());

        return ResponseEntity.ok()
                .headers(headers)
                .body(content);
    }

    // ==========================
    // Donation Receipt

    @PostMapping("/receipt")
    public ResponseEntity<DonationReceiptResponse> generateReceipt(
            @PathVariable Long ngoId, @PathVariable Long donationId) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(donationService.generateReceipt(ngoId, donationId));
    }

    @GetMapping("/receipt/download")
    public ResponseEntity<byte[]> downloadReceipt(
            @PathVariable Long ngoId, @PathVariable Long donationId) {

        byte[] content = donationService.downloadReceipt(ngoId, donationId);
        return pdfResponse(content, "receipt-" + donationId + ".pdf");
    }

    @PostMapping("/receipt/email")
    public ResponseEntity<Void> emailReceipt(
            @PathVariable Long ngoId, @PathVariable Long donationId) {

        donationService.emailReceipt(ngoId, donationId);
        return ResponseEntity.ok().build();
    }
    // ==========================

    // ==========================
    // 80G Receipt

    @PostMapping("/80g-receipt")
    public ResponseEntity<Donation80GReceiptResponse> generate80GReceipt(
            @PathVariable Long ngoId, @PathVariable Long donationId) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(donationService.generate80GReceipt(ngoId, donationId));
    }

    @GetMapping("/80g-receipt/download")
    public ResponseEntity<byte[]> download80GReceipt(
            @PathVariable Long ngoId, @PathVariable Long donationId) {

        byte[] content = donationService.download80GReceipt(ngoId, donationId);
        return pdfResponse(content, "80g-receipt-" + donationId + ".pdf");
    }

    @PostMapping("/80g-receipt/email")
    public ResponseEntity<Void> email80GReceipt(
            @PathVariable Long ngoId, @PathVariable Long donationId) {

        donationService.email80GReceipt(ngoId, donationId);
        return ResponseEntity.ok().build();
    }
    // ==========================

    // ==========================
    // Donation Certificate

    @PostMapping("/certificate")
    public ResponseEntity<DonationCertificateResponse> generateCertificate(
            @PathVariable Long ngoId, @PathVariable Long donationId) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(donationService.generateCertificate(ngoId, donationId));
    }

    @GetMapping("/certificate/download")
    public ResponseEntity<byte[]> downloadCertificate(
            @PathVariable Long ngoId, @PathVariable Long donationId) {

        byte[] content = donationService.downloadCertificate(ngoId, donationId);
        return pdfResponse(content, "certificate-" + donationId + ".pdf");
    }

    @PostMapping("/certificate/email")
    public ResponseEntity<Void> emailCertificate(
            @PathVariable Long ngoId, @PathVariable Long donationId) {

        donationService.emailCertificate(ngoId, donationId);
        return ResponseEntity.ok().build();
    }
    // ==========================
}
