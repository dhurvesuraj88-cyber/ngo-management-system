package com.ngo.vendormanagement.dto.request;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorPaymentRequest {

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
}