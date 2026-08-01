package com.ngo.fundraising.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * A single row in the goal-achievement report: how close (or how far
 * past) a campaign is relative to its target.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoalAchievementResponse {

    private Long campaignId;

    private String campaignCode;

    private String campaignName;

    private BigDecimal targetAmount;

    private BigDecimal currentAmount;

    private double percentageCompleted;

    private boolean goalAchieved;
}
