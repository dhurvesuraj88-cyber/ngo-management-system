package com.ngo.donation.gateway;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ngo.profile.exception.BusinessRuleViolationException;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.Webhook;
import com.stripe.param.PaymentIntentCreateParams;

/**
 * Thin wrapper around the official {@code stripe-java} SDK. Stripe is
 * the secondary/optional gateway per the module spec — Razorpay is the
 * primary path. Requires a real {@code donation.stripe.secret-key} /
 * {@code webhook-secret} in application.properties; the defaults are
 * placeholders.
 *
 * <p>Like {@link RazorpayGatewayService}, this is written against the
 * documented Stripe Java SDK API but has not been exercised against a
 * live Stripe account from this environment (no network access to
 * stripe.com here) — please smoke-test against your own test-mode keys
 * before going live.</p>
 */
@Component
public class StripeGatewayService {

    private final String secretKey;
    private final String webhookSecret;

    public StripeGatewayService(
            @Value("${donation.stripe.secret-key}") String secretKey,
            @Value("${donation.stripe.webhook-secret}") String webhookSecret) {
        this.secretKey = secretKey;
        this.webhookSecret = webhookSecret;
    }

    /**
     * Creates a Stripe PaymentIntent for the given amount. {@code amount}
     * is in the donation's major currency unit; Stripe's API expects
     * the smallest currency unit (cents), so it's multiplied by 100
     * here — note this assumes a 2-decimal-place currency (true for
     * INR/USD; zero-decimal currencies like JPY would need different
     * handling if ever supported).
     */
    public GatewayOrderResult createPaymentIntent(BigDecimal amount, String currency, String receiptRef) {

        com.stripe.Stripe.apiKey = secretKey;

        try {
            Map<String, String> metadata = new HashMap<>();
            metadata.put("receipt", receiptRef);

            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(amount.multiply(BigDecimal.valueOf(100)).longValueExact())
                    .setCurrency(currency.toLowerCase())
                    .putAllMetadata(metadata)
                    .build();

            PaymentIntent intent = PaymentIntent.create(params);

            return GatewayOrderResult.builder()
                    .orderOrIntentId(intent.getId())
                    .clientSecret(intent.getClientSecret())
                    .amount(amount)
                    .currency(currency)
                    .build();

        } catch (StripeException e) {
            throw new BusinessRuleViolationException("Failed to create Stripe payment intent: " + e.getMessage());
        }
    }

    /**
     * Retrieves the PaymentIntent server-side and checks whether Stripe
     * itself considers it succeeded — used by the manual "verify"
     * endpoint as a synchronous check; the webhook handler in
     * {@code DonationWebhookController} is the authoritative path.
     */
    public boolean isPaymentIntentSucceeded(String paymentIntentId) {

        com.stripe.Stripe.apiKey = secretKey;

        try {
            PaymentIntent intent = PaymentIntent.retrieve(paymentIntentId);
            return "succeeded".equals(intent.getStatus());
        } catch (StripeException e) {
            return false;
        }
    }

    public Event constructWebhookEvent(String payload, String signatureHeader) {

        try {
            return Webhook.constructEvent(payload, signatureHeader, webhookSecret);
        } catch (SignatureVerificationException e) {
            return null;
        }
    }
}
