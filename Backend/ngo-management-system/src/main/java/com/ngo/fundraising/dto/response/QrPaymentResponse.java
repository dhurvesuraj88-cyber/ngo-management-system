package com.ngo.fundraising.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QrPaymentResponse {

    private Long id;

    private Long campaignId;

    private String qrCodeUrl;

    private String paymentProvider;

    private String upiId;

    private String bankName;

    private String accountName;

    private boolean qrActive;

    private LocalDate generatedDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
