package com.ngo.donation.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.donation.service.DonationService;

import lombok.RequiredArgsConstructor;

/**
 * Server-to-server webhook receivers for Razorpay and Stripe — the
 * authoritative source of truth for payment status, independent of
 * whether the donor's browser successfully calls back to
 * {@code DonationPaymentController}'s verify endpoints after payment
 * (network drops, closed tabs, etc. shouldn't leave a donation stuck
 * PENDING forever).
 *
 * <p>Configure these URLs in the Razorpay/Stripe dashboards:
 * {@code POST https://<host>/api/webhooks/donations/razorpay} and
 * {@code POST https://<host>/api/webhooks/donations/stripe}.</p>
 */
@RestController
@RequestMapping("/api/webhooks/donations")
@RequiredArgsConstructor
public class DonationWebhookController {

    private final DonationService donationService;

    @PostMapping("/razorpay")
    public ResponseEntity<Void> razorpayWebhook(
            @RequestBody String payload,
            @RequestHeader("X-Razorpay-Signature") String signature) {

        donationService.handleRazorpayWebhook(payload, signature);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/stripe")
    public ResponseEntity<Void> stripeWebhook(
            @RequestBody String payload,
            @RequestHeader("Stripe-Signature") String signature) {

        donationService.handleStripeWebhook(payload, signature);

        return ResponseEntity.ok().build();
    }
}
