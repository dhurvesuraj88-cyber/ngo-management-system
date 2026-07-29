package com.ngo.fundraising.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * A single row in the top-campaigns-by-amount-raised report.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TopCampaignResponse {

    private Long campaignId;

    private String campaignCode;

    private String campaignName;

    private BigDecimal targetAmount;

    private BigDecimal currentAmount;

    private double percentageCompleted;

    private long numberOfDonors;
}
