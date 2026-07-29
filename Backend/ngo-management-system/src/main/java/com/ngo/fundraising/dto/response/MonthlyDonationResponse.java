package com.ngo.fundraising.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * A single row in the monthly-donations report: total amount and
 * donation count raised in one calendar month.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonthlyDonationResponse {

    private int year;

    private int month;

    private BigDecimal totalAmount;

    private long donationCount;
}
