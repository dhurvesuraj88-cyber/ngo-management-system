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
public class VendorBillResponse {

    private Long billId;

    private Long vendorId;

    private String vendorName;

    private String vendorMobile;

    private String billNumber;

    private String invoiceNumber;

    private LocalDate billDate;

    private LocalDate dueDate;

    private BigDecimal billAmount;

    private BigDecimal taxAmount;

    private BigDecimal totalAmount;

    private String paymentMethod;

    private String status;

    private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}