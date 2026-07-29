package com.ngo.fundraising.dto.request;

import com.ngo.fundraising.entity.enums.PaymentMethod;
import com.ngo.fundraising.entity.enums.PaymentStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateDonationRequest {

    @NotBlank(message = "Donor name is required")
    @Size(max = 150)
    private String donorName;

    @Email(message = "Invalid donor email")
    private String donorEmail;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid donor phone number")
    private String donorPhone;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter ISO code, e.g. INR")
    private String currency;

    private LocalDate donationDate;

    @NotNull(message = "Payment method is required")
    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    @Size(max = 100)
    private String transactionId;

    private boolean anonymousDonation;

    private String remarks;
}
