package com.ngo.donation.gateway;

import java.math.BigDecimal;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ngo.profile.exception.BusinessRuleViolationException;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;

/**
 * Thin wrapper around the official {@code razorpay-java} SDK. Requires
 * real {@code donation.razorpay.key-id} / {@code key-secret} /
 * {@code webhook-secret} values in application.properties — the
 * defaults are placeholders and every call here will fail against the
 * live Razorpay API until they're replaced.
 *
 * <p>This code is written against the documented Razorpay Java SDK API
 * but has not been exercised against a live Razorpay account from this
 * environment (no network access to razorpay.com here) — please smoke-test
 * order creation and signature verification against your own test-mode
 * keys before going live.</p>
 */
@Component
public class RazorpayGatewayService {

    private final String keyId;
    private final String keySecret;
    private final String webhookSecret;

    public RazorpayGatewayService(
            @Value("${donation.razorpay.key-id}") String keyId,
            @Value("${donation.razorpay.key-secret}") String keySecret,
            @Value("${donation.razorpay.webhook-secret}") String webhookSecret) {
        this.keyId = keyId;
        this.keySecret = keySecret;
        this.webhookSecret = webhookSecret;
    }

    public String getPublicKeyId() {
        return keyId;
    }

    /**
     * Creates a Razorpay order for the given amount. {@code amount} is
     * in the donation's major currency unit (e.g. rupees); Razorpay's
     * API expects the smallest currency unit (paise), so it's
     * multiplied by 100 here.
     */
    public GatewayOrderResult createOrder(BigDecimal amount, String currency, String receiptRef) {

        try {
            RazorpayClient client = new RazorpayClient(keyId, keySecret);

            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", amount.multiply(BigDecimal.valueOf(100)).longValueExact());
            orderRequest.put("currency", currency);
            orderRequest.put("receipt", receiptRef);
            orderRequest.put("payment_capture", 1);

            Order order = client.orders.create(orderRequest);

            return GatewayOrderResult.builder()
                    .orderOrIntentId(order.get("id"))
                    .amount(amount)
                    .currency(currency)
                    .build();

        } catch (RazorpayException e) {
            throw new BusinessRuleViolationException("Failed to create Razorpay order: " + e.getMessage());
        }
    }

    /**
     * Verifies the signature returned to the frontend by Razorpay
     * Checkout after a successful payment (the standard client-side
     * verification step — the webhook in {@code DonationWebhookController}
     * is the authoritative, server-to-server confirmation and should
     * still be relied on for finalizing payment state).
     */
    public boolean verifyPaymentSignature(String orderId, String paymentId, String signature) {

        try {
            JSONObject options = new JSONObject();
            options.put("razorpay_order_id", orderId);
            options.put("razorpay_payment_id", paymentId);
            options.put("razorpay_signature", signature);

            return Utils.verifyPaymentSignature(options, keySecret);

        } catch (RazorpayException e) {
            return false;
        }
    }

    public boolean verifyWebhookSignature(String payload, String signature) {

        try {
            return Utils.verifyWebhookSignature(payload, signature, webhookSecret);
        } catch (RazorpayException e) {
            return false;
        }
    }
}
