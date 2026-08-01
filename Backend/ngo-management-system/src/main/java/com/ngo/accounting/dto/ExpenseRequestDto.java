package com.ngo.accounting.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.ngo.accounting.enums.ExpenseCategory;
import com.ngo.accounting.enums.PaymentMode;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseRequestDto {
    private String payeeVendorName;
    private ExpenseCategory category;
    private Long chartOfAccountId;
    private Long bankAccountId;
    private BigDecimal amount;
    private LocalDate expenseDate;
    private PaymentMode paymentMode;
    private String referenceNumber;
    private String billReceiptNo;
    private String remarks;
}
