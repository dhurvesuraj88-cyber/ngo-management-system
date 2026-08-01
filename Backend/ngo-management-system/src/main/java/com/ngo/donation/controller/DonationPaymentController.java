package com.ngo.donation.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ngo.donation.dto.request.VerifyRazorpayPaymentRequest;
import com.ngo.donation.dto.request.VerifyStripePaymentRequest;
import com.ngo.donation.dto.response.DonationResponse;
import com.ngo.donation.dto.response.PaymentOrderResponse;
import com.ngo.donation.service.DonationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ngos/{ngoId}/donations/{donationId}/payment")
@RequiredArgsConstructor
@Validated
public class DonationPaymentController {

    private final DonationService donationService;

    @PostMapping("/create-order")
    public ResponseEntity<PaymentOrderResponse> createPaymentOrder(
            @PathVariable Long ngoId,
            @PathVariable Long donationId) {

        return ResponseEntity.ok(
                donationService.createPaymentOrder(ngoId, donationId));
    }

    @PostMapping("/verify-razorpay")
    public ResponseEntity<DonationResponse> verifyRazorpayPayment(
            @PathVariable Long ngoId,
            @PathVariable Long donationId,
            @Valid @RequestBody VerifyRazorpayPaymentRequest request) {

        return ResponseEntity.ok(
                donationService.verifyRazorpayPayment(ngoId, donationId, request));
    }

    @PostMapping("/verify-stripe")
    public ResponseEntity<DonationResponse> verifyStripePayment(
            @PathVariable Long ngoId,
            @PathVariable Long donationId,
            @Valid @RequestBody VerifyStripePaymentRequest request) {

        return ResponseEntity.ok(
                donationService.verifyStripePayment(ngoId, donationId, request));
    }
}
