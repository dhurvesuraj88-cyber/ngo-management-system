package com.ngo.vendormanagement.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorPaymentResponse {

    private Long paymentId;

    private Long vendorId;

    private Long billId;

    private String paymentReference;

    private LocalDate paymentDate;

    private BigDecimal paymentAmount;

    private String paymentMethod;

    private String transactionId;

    private String bankName;

    private String paymentStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}