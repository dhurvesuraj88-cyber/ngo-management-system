package com.ngo.fundraising.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Extended per-campaign statistics beyond the basic goal-progress
 * snapshot: donation volume and value distribution.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CampaignStatisticsResponse {

    private Long campaignId;

    private BigDecimal goalAmount;

    private BigDecimal totalRaised;

    private BigDecimal remainingAmount;

    private double percentageCompleted;

    private boolean goalAchieved;

    private long numberOfDonors;

    private long totalDonations;

    private BigDecimal averageDonation;

    private BigDecimal largestDonation;
}
