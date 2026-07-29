package com.ngo.fundraising.dto.response;

import com.ngo.fundraising.entity.enums.CampaignStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CampaignResponse {

    private Long id;

    private String campaignCode;

    private String campaignName;

    private String campaignDescription;

    private String campaignCategory;

    private String campaignType;

    private String organizerName;

    private String organizerEmail;

    private String organizerPhone;

    private BigDecimal targetAmount;

    private BigDecimal currentAmount;

    private String currency;

    private LocalDate startDate;

    private LocalDate endDate;

    private CampaignStatus campaignStatus;

    private String bannerImageUrl;

    private String qrCodeImageUrl;

    private String socialShareUrl;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
