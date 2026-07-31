package com.ngo.donation.dto.response;

import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardStatsResponse {

    private long totalDonationsCount;

    private BigDecimal totalAmountRaised;

    private long todaysDonationsCount;

    private BigDecimal todaysAmount;

    private long monthlyDonationsCount;

    private BigDecimal monthlyAmount;

    private long yearlyDonationsCount;

    private BigDecimal yearlyAmount;

    private long pendingDonationsCount;

    private long failedDonationsCount;

    private long cashDonationsCount;

    private long onlineDonationsCount;

    private long activeRecurringSchedulesCount;

    private long donationsFromRecurringCount;

    private List<TopDonorSummary> topDonors;

    private List<DonationTrendPoint> donationTrends;
}
