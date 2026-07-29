package com.ngo.fundraising.service.impl;

import com.ngo.fundraising.dto.response.CampaignProgressResponse;
import com.ngo.fundraising.dto.response.DonationSummaryResponse;
import com.ngo.fundraising.dto.response.GoalAchievementResponse;
import com.ngo.fundraising.dto.response.MonthlyDonationResponse;
import com.ngo.fundraising.dto.response.ReportSummaryResponse;
import com.ngo.fundraising.dto.response.TopCampaignResponse;
import com.ngo.fundraising.entity.Campaign;
import com.ngo.fundraising.entity.enums.CampaignStatus;
import com.ngo.fundraising.entity.enums.PaymentStatus;
import com.ngo.fundraising.repository.CampaignRepository;
import com.ngo.fundraising.repository.DonationRepository;
import com.ngo.fundraising.service.CampaignReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Computes organization-wide fundraising reports by combining counts
 * and sums from {@link CampaignRepository} and {@link DonationRepository},
 * mirroring the aggregation approach used by the Event Management
 * module's {@code EventDashboardServiceImpl}.
 */
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CampaignReportServiceImpl implements CampaignReportService {

    private final CampaignRepository campaignRepository;
    private final DonationRepository donationRepository;

    private double percentageOf(BigDecimal raised, BigDecimal target) {
        return target != null && target.compareTo(BigDecimal.ZERO) > 0
                ? raised.multiply(BigDecimal.valueOf(100)).divide(target, 2, RoundingMode.HALF_UP).doubleValue()
                : 0.0;
    }

    @Override
    public ReportSummaryResponse getSummary() {

        long totalCampaigns = campaignRepository.countByDeletedFalse();
        long activeCampaigns = campaignRepository.countByDeletedFalseAndCampaignStatus(CampaignStatus.ACTIVE);
        long completedCampaigns = campaignRepository.countByDeletedFalseAndCampaignStatus(CampaignStatus.COMPLETED);

        long totalDonations = donationRepository.countByDeletedFalseAndPaymentStatus(PaymentStatus.SUCCESS);
        BigDecimal totalAmountRaised = donationRepository.sumSuccessfulAmount();

        BigDecimal averageDonation = totalDonations > 0
                ? totalAmountRaised.divide(BigDecimal.valueOf(totalDonations), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        return ReportSummaryResponse.builder()
                .totalCampaigns(totalCampaigns)
                .activeCampaigns(activeCampaigns)
                .completedCampaigns(completedCampaigns)
                .totalDonations(totalDonations)
                .totalAmountRaised(totalAmountRaised)
                .averageDonation(averageDonation)
                .build();
    }

    @Override
    public List<TopCampaignResponse> getTopCampaigns() {

        return campaignRepository.findTop10ByDeletedFalseOrderByCurrentAmountDesc()
                .stream()
                .map(campaign -> TopCampaignResponse.builder()
                        .campaignId(campaign.getId())
                        .campaignCode(campaign.getCampaignCode())
                        .campaignName(campaign.getCampaignName())
                        .targetAmount(campaign.getTargetAmount())
                        .currentAmount(campaign.getCurrentAmount())
                        .percentageCompleted(percentageOf(campaign.getCurrentAmount(), campaign.getTargetAmount()))
                        .numberOfDonors(donationRepository.countByCampaignIdAndDeletedFalseAndPaymentStatus(
                                campaign.getId(), PaymentStatus.SUCCESS))
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public List<MonthlyDonationResponse> getMonthlyDonations() {

        return donationRepository.sumAmountGroupedByMonth()
                .stream()
                .map(row -> MonthlyDonationResponse.builder()
                        .year(((Number) row[0]).intValue())
                        .month(((Number) row[1]).intValue())
                        .totalAmount((BigDecimal) row[2])
                        .donationCount(((Number) row[3]).longValue())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public List<CampaignProgressResponse> getCampaignProgress() {

        return campaignRepository.findByDeletedFalse()
                .stream()
                .map(this::buildProgress)
                .collect(Collectors.toList());
    }

    private CampaignProgressResponse buildProgress(Campaign campaign) {

        BigDecimal remaining = campaign.getTargetAmount().subtract(campaign.getCurrentAmount()).max(BigDecimal.ZERO);
        double percentageCompleted = percentageOf(campaign.getCurrentAmount(), campaign.getTargetAmount());

        return CampaignProgressResponse.builder()
                .campaignId(campaign.getId())
                .campaignCode(campaign.getCampaignCode())
                .campaignName(campaign.getCampaignName())
                .campaignStatus(campaign.getCampaignStatus())
                .startDate(campaign.getStartDate())
                .endDate(campaign.getEndDate())
                .targetAmount(campaign.getTargetAmount())
                .currentAmount(campaign.getCurrentAmount())
                .remainingAmount(remaining)
                .percentageCompleted(percentageCompleted)
                .goalAchieved(campaign.getCurrentAmount().compareTo(campaign.getTargetAmount()) >= 0)
                .build();
    }

    @Override
    public DonationSummaryResponse getDonationSummary() {

        long totalDonations = donationRepository.countByDeletedFalse();
        BigDecimal totalAmount = donationRepository.sumSuccessfulAmount();

        Map<String, BigDecimal> amountByPaymentMethod = donationRepository.sumAmountGroupedByPaymentMethod()
                .stream()
                .collect(Collectors.toMap(
                        row -> String.valueOf(row[0]),
                        row -> (BigDecimal) row[1],
                        (a, b) -> a,
                        LinkedHashMap::new));

        Map<String, Long> countByPaymentStatus = donationRepository.countGroupedByPaymentStatus()
                .stream()
                .collect(Collectors.toMap(
                        row -> String.valueOf(row[0]),
                        row -> ((Number) row[1]).longValue(),
                        (a, b) -> a,
                        LinkedHashMap::new));

        return DonationSummaryResponse.builder()
                .totalDonations(totalDonations)
                .totalAmount(totalAmount)
                .amountByPaymentMethod(amountByPaymentMethod)
                .countByPaymentStatus(countByPaymentStatus)
                .build();
    }

    @Override
    public List<GoalAchievementResponse> getGoalAchievement() {

        return campaignRepository.findByDeletedFalse()
                .stream()
                .map(campaign -> GoalAchievementResponse.builder()
                        .campaignId(campaign.getId())
                        .campaignCode(campaign.getCampaignCode())
                        .campaignName(campaign.getCampaignName())
                        .targetAmount(campaign.getTargetAmount())
                        .currentAmount(campaign.getCurrentAmount())
                        .percentageCompleted(percentageOf(campaign.getCurrentAmount(), campaign.getTargetAmount()))
                        .goalAchieved(campaign.getCurrentAmount().compareTo(campaign.getTargetAmount()) >= 0)
                        .build())
                .collect(Collectors.toList());
    }
}
