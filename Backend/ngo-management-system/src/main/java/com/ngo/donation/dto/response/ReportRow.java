package com.ngo.donation.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * One aggregated row in a donation report — the grouping label means
 * something different per {@code DonationReportType} (a date, a mode,
 * a category, a campaign name, or a donor name) but the shape is
 * always the same: a label, a count, and a total amount.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportRow {

    private String label;

    private long donationCount;

    private BigDecimal totalAmount;
}
