package com.ngo.fundraising.dto.request;

import com.ngo.fundraising.entity.enums.CampaignStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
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
public class UpdateCampaignRequest {

    @Size(max = 50)
    private String campaignCode;

    @Size(max = 255)
    private String campaignName;

    private String campaignDescription;

    @Size(max = 100)
    private String campaignCategory;

    @Size(max = 100)
    private String campaignType;

    @Size(max = 150)
    private String organizerName;

    @Email(message = "Invalid organizer email")
    private String organizerEmail;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid organizer phone number")
    private String organizerPhone;

    @Positive(message = "Target amount must be positive")
    private BigDecimal targetAmount;

    @Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter ISO code, e.g. INR")
    private String currency;

    private LocalDate startDate;

    private LocalDate endDate;

    private CampaignStatus campaignStatus;

    @Size(max = 500)
    private String bannerImageUrl;

    @Size(max = 500)
    private String qrCodeImageUrl;

    @Size(max = 500)
    private String socialShareUrl;

    private String remarks;
}
