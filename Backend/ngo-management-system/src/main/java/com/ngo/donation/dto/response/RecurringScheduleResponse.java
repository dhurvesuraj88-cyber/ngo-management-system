package com.ngo.donation.dto.response;

import com.ngo.donation.entity.enums.DonationCategory;
import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonorType;
import com.ngo.donation.entity.enums.RecurringFrequency;
import com.ngo.donation.entity.enums.RecurringStatus;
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
public class RecurringScheduleResponse {

    private Long id;

    private String donorName;

    private DonorType donorType;

    private String email;

    private String phone;

    private String panNumber;

    private BigDecimal amount;

    private String currency;

    private String purpose;

    private Long campaignId;

    private String campaignName;

    private DonationCategory category;

    private String customCategoryName;

    private DonationMode mode;

    private RecurringFrequency frequency;

    private LocalDate startDate;

    private LocalDate endDate;

    private LocalDate nextDueDate;

    private RecurringStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
