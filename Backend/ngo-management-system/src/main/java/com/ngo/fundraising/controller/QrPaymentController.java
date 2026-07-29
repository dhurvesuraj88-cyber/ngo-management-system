package com.ngo.fundraising.controller;

import com.ngo.fundraising.dto.request.CreateQrPaymentRequest;
import com.ngo.fundraising.dto.request.UpdateQrPaymentRequest;
import com.ngo.fundraising.dto.response.QrPaymentResponse;
import com.ngo.fundraising.service.QrPaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for a campaign's QR-code payment configuration. Backend
 * record-keeping only — no payment gateway is integrated.
 */
@RestController
@RequestMapping("/api/fundraising/campaigns/{campaignId}/qr")
@RequiredArgsConstructor
@Validated
public class QrPaymentController {

    private final QrPaymentService qrPaymentService;

    @PostMapping
    public ResponseEntity<QrPaymentResponse> generateQrPayment(
            @PathVariable Long campaignId,
            @Valid @RequestBody CreateQrPaymentRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(qrPaymentService.generateQrPayment(campaignId, request));
    }

    @PutMapping
    public ResponseEntity<QrPaymentResponse> updateQrPayment(
            @PathVariable Long campaignId,
            @Valid @RequestBody UpdateQrPaymentRequest request) {

        return ResponseEntity.ok(
                qrPaymentService.updateQrPayment(campaignId, request));
    }

    @PatchMapping("/disable")
    public ResponseEntity<QrPaymentResponse> disableQrPayment(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                qrPaymentService.disableQrPayment(campaignId));
    }

    @GetMapping
    public ResponseEntity<QrPaymentResponse> getQrPayment(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                qrPaymentService.getQrPayment(campaignId));
    }
}
