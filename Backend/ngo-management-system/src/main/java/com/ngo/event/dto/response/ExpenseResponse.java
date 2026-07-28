package com.ngo.event.dto.response;

import com.ngo.event.entity.enums.ExpenseCategory;
import com.ngo.event.entity.enums.PaymentMode;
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
public class ExpenseResponse {

    private Long id;

    private Long eventId;

    private ExpenseCategory expenseCategory;

    private String expenseTitle;

    private String vendorName;

    private String invoiceNumber;

    private PaymentMode paymentMode;

    private BigDecimal amount;

    private LocalDate expenseDate;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
