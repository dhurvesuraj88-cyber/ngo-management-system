package com.ngo.fundraising.service.impl;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ngo.donation.entity.enums.DonationStatus;
import com.ngo.donation.repository.DonationRepository;
import com.ngo.fundraising.common.PageResponse;
import com.ngo.fundraising.dto.request.CreateCampaignRequest;
import com.ngo.fundraising.dto.request.UpdateCampaignRequest;
import com.ngo.fundraising.dto.request.UpdateGoalRequest;
import com.ngo.fundraising.dto.response.CampaignResponse;
import com.ngo.fundraising.dto.response.CampaignStatisticsResponse;
import com.ngo.fundraising.dto.response.GoalProgressResponse;
import com.ngo.fundraising.entity.Campaign;
import com.ngo.fundraising.entity.enums.CampaignStatus;
import com.ngo.fundraising.exception.DuplicateResourceException;
import com.ngo.fundraising.exception.ResourceNotFoundException;
import com.ngo.fundraising.exception.ValidationException;
import com.ngo.fundraising.mapper.CampaignMapper;
import com.ngo.fundraising.repository.CampaignRepository;
import com.ngo.fundraising.service.CampaignService;
import com.ngo.fundraising.util.CampaignSpecifications;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class CampaignServiceImpl implements CampaignService {

    private final CampaignRepository campaignRepository;
    private final DonationRepository donationRepository;
    private final CampaignMapper campaignMapper;

    // ============================================================
    // PRIVATE HELPERS
    // ============================================================

    private Campaign getCampaignEntity(Long campaignId) {

        return campaignRepository.findByIdAndDeletedFalse(campaignId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Campaign", campaignId));
    }

    private GoalProgressResponse buildGoalProgress(Campaign campaign) {

        BigDecimal goalAmount = campaign.getTargetAmount();
        BigDecimal totalRaised = campaign.getCurrentAmount();
        BigDecimal remainingAmount = goalAmount.subtract(totalRaised).max(BigDecimal.ZERO);

        double percentageCompleted = goalAmount.compareTo(BigDecimal.ZERO) > 0
                ? totalRaised.multiply(BigDecimal.valueOf(100))
                        .divide(goalAmount, 2, RoundingMode.HALF_UP)
                        .doubleValue()
                : 0.0;

        long numberOfDonors =
                donationRepository.countByCampaignIdAndStatusAndDeletedFalse(
                        campaign.getId(),
                        DonationStatus.SUCCESS);

        return GoalProgressResponse.builder()
                .campaignId(campaign.getId())
                .goalAmount(goalAmount)
                .totalRaised(totalRaised)
                .remainingAmount(remainingAmount)
                .percentageCompleted(percentageCompleted)
                .numberOfDonors(numberOfDonors)
                .goalAchieved(totalRaised.compareTo(goalAmount) >= 0)
                .build();
    }

    // ============================================================
    // CAMPAIGN CRUD
    // ============================================================

    @Override
    public CampaignResponse createCampaign(CreateCampaignRequest request) {

        if (campaignRepository.existsByCampaignCode(request.getCampaignCode())) {
            throw DuplicateResourceException.forField("Campaign", "campaignCode", request.getCampaignCode());
        }

        if (request.getEndDate() != null && request.getStartDate() != null
                && request.getEndDate().isBefore(request.getStartDate())) {
            throw new ValidationException("End date cannot be before start date.");
        }

        Campaign campaign = campaignMapper.toEntity(request);

        campaign = campaignRepository.save(campaign);

        return campaignMapper.toResponse(campaign);
    }

    @Override
    public CampaignResponse updateCampaign(Long campaignId, UpdateCampaignRequest request) {

        Campaign campaign = getCampaignEntity(campaignId);

        if (request.getCampaignCode() != null
                && !request.getCampaignCode().equals(campaign.getCampaignCode())
                && campaignRepository.existsByCampaignCode(request.getCampaignCode())) {

            throw DuplicateResourceException.forField("Campaign", "campaignCode", request.getCampaignCode());
        }

        LocalDate effectiveStartDate = request.getStartDate() != null ? request.getStartDate() : campaign.getStartDate();
        LocalDate effectiveEndDate = request.getEndDate() != null ? request.getEndDate() : campaign.getEndDate();

        if (effectiveEndDate != null && effectiveStartDate != null && effectiveEndDate.isBefore(effectiveStartDate)) {
            throw new ValidationException("End date cannot be before start date.");
        }

        campaignMapper.updateEntity(request, campaign);

        campaign = campaignRepository.save(campaign);

        return campaignMapper.toResponse(campaign);
    }

    @Override
    @Transactional(readOnly = true)
    public CampaignResponse getCampaign(Long campaignId) {

        return campaignMapper.toResponse(getCampaignEntity(campaignId));
    }

    @Override
    public void deleteCampaign(Long campaignId) {

        Campaign campaign = getCampaignEntity(campaignId);

        campaign.setDeleted(true);

        campaignRepository.save(campaign);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<CampaignResponse> searchCampaigns(String keyword,
                                                             CampaignStatus campaignStatus,
                                                             String campaignCategory,
                                                             LocalDate startDateFrom,
                                                             LocalDate startDateTo,
                                                             Pageable pageable) {

        Page<Campaign> page = campaignRepository.findAll(
                CampaignSpecifications.build(keyword, campaignStatus, campaignCategory, startDateFrom, startDateTo),
                pageable);

        return PageResponse.from(page.map(campaignMapper::toResponse));
    }

    // ============================================================
    // GOAL TRACKING
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public GoalProgressResponse getGoalProgress(Long campaignId) {

        return buildGoalProgress(getCampaignEntity(campaignId));
    }

    @Override
    public GoalProgressResponse updateGoal(Long campaignId, UpdateGoalRequest request) {

        Campaign campaign = getCampaignEntity(campaignId);

        if (request.getTargetAmount().compareTo(campaign.getCurrentAmount()) < 0) {
            throw new ValidationException(
                    "New target amount cannot be lower than the amount already raised.");
        }

        campaign.setTargetAmount(request.getTargetAmount());

        campaign = campaignRepository.save(campaign);

        return buildGoalProgress(campaign);
    }

    @Override
    @Transactional(readOnly = true)
    public CampaignStatisticsResponse getCampaignStatistics(Long campaignId) {

        Campaign campaign = getCampaignEntity(campaignId);

        GoalProgressResponse progress = buildGoalProgress(campaign);

        long totalDonations = donationRepository.countByCampaignIdAndDeletedFalse(campaignId);

        BigDecimal averageDonation = totalDonations > 0
                ? progress.getTotalRaised().divide(BigDecimal.valueOf(totalDonations), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        BigDecimal largestDonation =
                donationRepository.maxSuccessfulAmountByCampaignId(
                        campaignId,
                        DonationStatus.SUCCESS);
        return CampaignStatisticsResponse.builder()
                .campaignId(campaignId)
                .goalAmount(progress.getGoalAmount())
                .totalRaised(progress.getTotalRaised())
                .remainingAmount(progress.getRemainingAmount())
                .percentageCompleted(progress.getPercentageCompleted())
                .goalAchieved(progress.isGoalAchieved())
                .numberOfDonors(progress.getNumberOfDonors())
                .totalDonations(totalDonations)
                .averageDonation(averageDonation)
                .largestDonation(largestDonation)
                .build();
    }
}
