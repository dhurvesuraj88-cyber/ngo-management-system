package com.ngo.donation.dto.request;

import com.ngo.donation.entity.enums.DonationCategory;
import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonationStatus;
import com.ngo.donation.entity.enums.DonationType;
import com.ngo.donation.entity.enums.DonorType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateDonationRequest {

    private LocalDate donationDate;

    private String donorName;

    private DonorType donorType;

    private String email;

    private String phone;

    private String address;

    private String city;

    private String state;

    private String country;

    private String pincode;

    private String panNumber;

    private String aadhaarNumber;

    private BigDecimal amount;

    private String currency;

    private String purpose;

    private Long campaignId;

    private String project;

    private DonationCategory category;

    private String customCategoryName;

    private DonationType donationType;

    private DonationMode mode;

    private DonationStatus status;

    private boolean anonymous;

    private String notes;

    private CreateOnlinePaymentRequest onlinePayment;

    private CreateOfflineCollectionRequest offlineCollection;
}
