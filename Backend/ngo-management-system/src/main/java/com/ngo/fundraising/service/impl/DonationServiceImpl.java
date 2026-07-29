package com.ngo.fundraising.service.impl;

import com.ngo.fundraising.common.PageResponse;
import com.ngo.fundraising.dto.request.CreateDonationRequest;
import com.ngo.fundraising.dto.request.UpdateDonationRequest;
import com.ngo.fundraising.dto.response.DonationResponse;
import com.ngo.fundraising.entity.Campaign;
import com.ngo.fundraising.entity.Donation;
import com.ngo.fundraising.entity.enums.PaymentStatus;
import com.ngo.fundraising.exception.DuplicateResourceException;
import com.ngo.fundraising.exception.ResourceNotFoundException;
import com.ngo.fundraising.mapper.DonationMapper;
import com.ngo.fundraising.repository.CampaignRepository;
import com.ngo.fundraising.repository.DonationRepository;
import com.ngo.fundraising.service.DonationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Manages donations against a campaign, and keeps
 * {@link Campaign#getCurrentAmount()} in sync as a running total of
 * successful donations — incrementing it when a donation is created or
 * transitions into {@link PaymentStatus#SUCCESS}, and decrementing it
 * when a successful donation's amount changes, its status moves away
 * from {@code SUCCESS}, or it is removed.
 */
@Service
@Transactional
@RequiredArgsConstructor
public class DonationServiceImpl implements DonationService {

    private final CampaignRepository campaignRepository;
    private final DonationRepository donationRepository;
    private final DonationMapper donationMapper;

    // ============================================================
    // PRIVATE HELPERS
    // ============================================================

    private Campaign getCampaignEntity(Long campaignId) {

        return campaignRepository.findByIdAndDeletedFalse(campaignId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Campaign", campaignId));
    }

    private Donation getDonationEntity(Long campaignId, Long donationId) {

        return donationRepository.findByCampaignIdAndIdAndDeletedFalse(campaignId, donationId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Donation", donationId));
    }

    private void adjustCampaignAmount(Campaign campaign, BigDecimal delta) {

        if (delta.compareTo(BigDecimal.ZERO) == 0) {
            return;
        }

        campaign.setCurrentAmount(campaign.getCurrentAmount().add(delta).max(BigDecimal.ZERO));

        campaignRepository.save(campaign);
    }

    private BigDecimal contributionOf(BigDecimal amount, PaymentStatus status) {
        return status == PaymentStatus.SUCCESS ? amount : BigDecimal.ZERO;
    }

    // ============================================================
    // DONATION CRUD
    // ============================================================

    @Override
    public DonationResponse createDonation(Long campaignId, CreateDonationRequest request) {

        Campaign campaign = getCampaignEntity(campaignId);

        if (request.getTransactionId() != null && !request.getTransactionId().isBlank()
                && donationRepository.existsByTransactionIdAndDeletedFalse(request.getTransactionId())) {

            throw DuplicateResourceException.forField("Donation", "transactionId", request.getTransactionId());
        }

        Donation donation = donationMapper.toEntity(request);
        donation.setCampaign(campaign);

        donation = donationRepository.save(donation);

        adjustCampaignAmount(campaign, contributionOf(donation.getAmount(), donation.getPaymentStatus()));

        return donationMapper.toResponse(donation);
    }

    @Override
    public DonationResponse updateDonation(Long campaignId, Long donationId, UpdateDonationRequest request) {

        Campaign campaign = getCampaignEntity(campaignId);

        Donation donation = getDonationEntity(campaignId, donationId);

        if (request.getTransactionId() != null && !request.getTransactionId().isBlank()
                && !request.getTransactionId().equals(donation.getTransactionId())
                && donationRepository.existsByTransactionIdAndDeletedFalse(request.getTransactionId())) {

            throw DuplicateResourceException.forField("Donation", "transactionId", request.getTransactionId());
        }

        BigDecimal previousContribution = contributionOf(donation.getAmount(), donation.getPaymentStatus());

        donationMapper.updateEntity(request, donation);

        donation = donationRepository.save(donation);

        BigDecimal newContribution = contributionOf(donation.getAmount(), donation.getPaymentStatus());

        adjustCampaignAmount(campaign, newContribution.subtract(previousContribution));

        return donationMapper.toResponse(donation);
    }

    @Override
    @Transactional(readOnly = true)
    public DonationResponse getDonation(Long campaignId, Long donationId) {

        getCampaignEntity(campaignId);

        return donationMapper.toResponse(getDonationEntity(campaignId, donationId));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<DonationResponse> getAllDonations(Long campaignId, PaymentStatus paymentStatus, Pageable pageable) {

        getCampaignEntity(campaignId);

        Page<Donation> page = paymentStatus != null
                ? donationRepository.findByCampaignIdAndPaymentStatusAndDeletedFalse(campaignId, paymentStatus, pageable)
                : donationRepository.findByCampaignIdAndDeletedFalse(campaignId, pageable);

        return PageResponse.from(page.map(donationMapper::toResponse));
    }

    @Override
    public void deleteDonation(Long campaignId, Long donationId) {

        Campaign campaign = getCampaignEntity(campaignId);

        Donation donation = getDonationEntity(campaignId, donationId);

        donation.setDeleted(true);

        donationRepository.save(donation);

        adjustCampaignAmount(campaign, contributionOf(donation.getAmount(), donation.getPaymentStatus()).negate());
    }
}
