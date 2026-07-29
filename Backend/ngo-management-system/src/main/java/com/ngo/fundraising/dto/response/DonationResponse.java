package com.ngo.fundraising.dto.response;

import com.ngo.fundraising.entity.enums.PaymentMethod;
import com.ngo.fundraising.entity.enums.PaymentStatus;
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
public class DonationResponse {

    private Long id;

    private Long campaignId;

    private String donorName;

    private String donorEmail;

    private String donorPhone;

    private BigDecimal amount;

    private String currency;

    private LocalDate donationDate;

    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private String transactionId;

    private boolean anonymousDonation;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
