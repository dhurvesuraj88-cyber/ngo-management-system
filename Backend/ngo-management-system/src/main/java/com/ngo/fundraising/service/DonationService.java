package com.ngo.fundraising.service;

import com.ngo.fundraising.common.PageResponse;
import com.ngo.fundraising.dto.request.CreateDonationRequest;
import com.ngo.fundraising.dto.request.UpdateDonationRequest;
import com.ngo.fundraising.dto.response.DonationResponse;
import com.ngo.fundraising.entity.enums.PaymentStatus;
import org.springframework.data.domain.Pageable;

public interface DonationService {

    DonationResponse createDonation(Long campaignId, CreateDonationRequest request);

    DonationResponse updateDonation(Long campaignId, Long donationId, UpdateDonationRequest request);

    DonationResponse getDonation(Long campaignId, Long donationId);

    PageResponse<DonationResponse> getAllDonations(Long campaignId, PaymentStatus paymentStatus, Pageable pageable);

    void deleteDonation(Long campaignId, Long donationId);
}
