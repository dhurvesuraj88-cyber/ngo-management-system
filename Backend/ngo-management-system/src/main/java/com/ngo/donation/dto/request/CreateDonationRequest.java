package com.ngo.donation.dto.request;

import com.ngo.donation.entity.enums.DonationCategory;
import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonationType;
import com.ngo.donation.entity.enums.DonorType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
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
public class CreateDonationRequest {

    @NotNull(message = "Donation date is required")
    @PastOrPresent
    private LocalDate donationDate;

    @NotBlank(message = "Donor name is required")
    @Size(max = 255)
    private String donorName;

    @NotNull(message = "Donor type is required")
    private DonorType donorType;

    @Email(message = "Invalid email")
    private String email;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid phone number")
    private String phone;

    private String address;

    private String city;

    private String state;

    private String country;

    @Pattern(regexp = "^[0-9]{6}$", message = "Invalid pincode")
    private String pincode;

    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message = "Invalid PAN format")
    private String panNumber;

    @Pattern(regexp = "^[0-9]{12}$", message = "Invalid Aadhaar number")
    private String aadhaarNumber;

    @NotNull(message = "Donation amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Donation amount must be greater than 0")
    private BigDecimal amount;

    @Size(max = 10)
    private String currency;

    private String purpose;

    //private String campaign;
    private Long campaignId;

    private String project;

    @NotNull(message = "Category is required")
    private DonationCategory category;

    @Size(max = 100)
    private String customCategoryName;

    @NotNull(message = "Donation type is required")
    private DonationType donationType;

    @NotNull(message = "Mode is required")
    private DonationMode mode;

    private boolean anonymous;

    private String notes;

    @Valid
    private CreateOnlinePaymentRequest onlinePayment;

    @Valid
    private CreateOfflineCollectionRequest offlineCollection;
}
