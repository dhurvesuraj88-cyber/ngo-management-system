package com.ngo.fundraising.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Organization-wide fundraising snapshot: campaign counts and overall
 * donation volume/value.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportSummaryResponse {

    private long totalCampaigns;

    private long activeCampaigns;

    private long completedCampaigns;

    private long totalDonations;

    private BigDecimal totalAmountRaised;

    private BigDecimal averageDonation;
}
