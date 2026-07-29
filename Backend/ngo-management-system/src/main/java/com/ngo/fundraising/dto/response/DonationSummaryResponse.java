package com.ngo.fundraising.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Organization-wide breakdown of donations by payment method and by
 * payment status.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonationSummaryResponse {

    private long totalDonations;

    private BigDecimal totalAmount;

    private Map<String, BigDecimal> amountByPaymentMethod;

    private Map<String, Long> countByPaymentStatus;
}
