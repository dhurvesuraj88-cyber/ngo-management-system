package com.ngo.donation.dto.request;

import com.ngo.donation.entity.enums.DonationCategory;
import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonationStatus;
import com.ngo.donation.entity.enums.DonationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Search and filter criteria for donations, bound from query parameters
 * on {@code GET /api/ngos/{ngoId}/donations/search}. Every field is
 * optional — only the filters actually supplied are applied, combined
 * with AND (see {@code DonationSpecification}).
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonationSearchRequest {

    private String donationNumber;

    private String donorName;

    private String phone;

    private String email;

    private String panNumber;

    private Long campaignId;

    private String project;

    private DonationStatus status;

    private DonationMode mode;

    private DonationType donationType;

    private DonationCategory category;

    private LocalDate dateFrom;

    private LocalDate dateTo;

    private BigDecimal amountMin;

    private BigDecimal amountMax;

    /**
     * When true/false, filters to donations that were/weren't generated
     * by a recurring schedule. Null (the default) means no filter.
     */
    private Boolean recurring;

    private Boolean anonymous;

    @Builder.Default
    private int page = 0;

    @Builder.Default
    private int size = 20;

    @Builder.Default
    private String sortBy = "donationDate";

    @Builder.Default
    private String sortDir = "DESC";
}
