package com.ngo.donation.dto.response;

import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OnlinePaymentResponse {

    private Long id;

    private DonationMode gateway;

    private String gatewayOrderId;

    private String transactionId;

    private String gatewayReference;

    private DonationStatus paymentStatus;

    private LocalDateTime paymentDate;

    private String failureReason;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
