package com.ngo.donation.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * One point on the donation trend chart — a calendar month
 * ({@code period}, formatted {@code yyyy-MM}) plus what was raised
 * and how many donations landed in it.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonationTrendPoint {

    private String period;

    private BigDecimal totalAmount;

    private long donationCount;
}
