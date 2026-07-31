package com.ngo.donation.dto.response;

import com.ngo.donation.entity.enums.DonationMode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * What the frontend needs to open the gateway's checkout flow. For
 * Razorpay, {@code orderId} + {@code publicKeyId} are enough to launch
 * Razorpay Checkout. For Stripe, {@code clientSecret} is what Stripe.js
 * needs to confirm the payment.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentOrderResponse {

    private DonationMode gateway;

    private String orderId;

    private String clientSecret;

    private String publicKeyId;

    private BigDecimal amount;

    private String currency;
}
