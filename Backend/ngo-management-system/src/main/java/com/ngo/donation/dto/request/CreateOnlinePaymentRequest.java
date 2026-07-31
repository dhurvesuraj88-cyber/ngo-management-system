package com.ngo.donation.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Gateway details for an online donation. Nested inside
 * {@link CreateDonationRequest}/{@link UpdateDonationRequest} — used
 * only when {@code donationType == ONLINE}. Most fields are populated
 * after the fact (order created, then payment confirmed via
 * {@code POST .../verify-payment} or a gateway webhook), so nothing
 * here is required at donation-creation time.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOnlinePaymentRequest {

    private String gatewayOrderId;

    private String transactionId;

    private String gatewayReference;

    private LocalDateTime paymentDate;

    private String failureReason;
}
