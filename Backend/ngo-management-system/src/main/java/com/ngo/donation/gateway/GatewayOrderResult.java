package com.ngo.donation.gateway;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Result of creating an order (Razorpay) or a PaymentIntent (Stripe)
 * with a gateway, before the donor has actually paid. {@code clientSecret}
 * is only populated for Stripe — Razorpay's checkout widget only needs
 * the order id plus the public key id.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GatewayOrderResult {

    private String orderOrIntentId;

    private String clientSecret;

    private BigDecimal amount;

    private String currency;
}
