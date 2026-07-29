package com.ngo.fundraising.dto.response;

import com.ngo.fundraising.entity.enums.CampaignStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A single row in the campaign-progress report.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CampaignProgressResponse {

    private Long campaignId;

    private String campaignCode;

    private String campaignName;

    private CampaignStatus campaignStatus;

    private LocalDate startDate;

    private LocalDate endDate;

    private BigDecimal targetAmount;

    private BigDecimal currentAmount;

    private BigDecimal remainingAmount;

    private double percentageCompleted;

    private boolean goalAchieved;
}
