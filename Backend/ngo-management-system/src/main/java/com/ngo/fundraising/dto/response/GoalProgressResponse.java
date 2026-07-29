package com.ngo.fundraising.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Point-in-time goal-tracking snapshot for a single campaign: how much
 * has been raised against the target, how much remains, and whether
 * the goal has been met.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoalProgressResponse {

    private Long campaignId;

    private BigDecimal goalAmount;

    private BigDecimal totalRaised;

    private BigDecimal remainingAmount;

    private double percentageCompleted;

    private long numberOfDonors;

    private boolean goalAchieved;
}
