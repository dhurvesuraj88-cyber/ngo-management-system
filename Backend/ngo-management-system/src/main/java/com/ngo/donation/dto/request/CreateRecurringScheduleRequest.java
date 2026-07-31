package com.ngo.donation.dto.request;

import com.ngo.donation.entity.enums.DonationCategory;
import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonorType;
import com.ngo.donation.entity.enums.RecurringFrequency;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
public class CreateRecurringScheduleRequest {

    @NotBlank(message = "Donor name is required")
    private String donorName;

    @NotNull(message = "Donor type is required")
    private DonorType donorType;

    @Email(message = "Invalid email")
    private String email;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid phone number")
    private String phone;

    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message = "Invalid PAN format")
    private String panNumber;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private BigDecimal amount;

    private String currency;

    private String purpose;

    private Long campaignId;
    @NotNull(message = "Category is required")
    private DonationCategory category;

    private String customCategoryName;

    @NotNull(message = "Mode is required")
    private DonationMode mode;

    @NotNull(message = "Frequency is required")
    private RecurringFrequency frequency;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    private LocalDate endDate;
}
