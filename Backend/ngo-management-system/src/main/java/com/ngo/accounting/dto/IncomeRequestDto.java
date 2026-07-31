package com.ngo.accounting.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.ngo.accounting.enums.IncomeType;
import com.ngo.accounting.enums.PaymentMode;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncomeRequestDto {
    private String sourceName;
    private IncomeType incomeType;
    private Long chartOfAccountId;
    private Long bankAccountId;
    private BigDecimal amount;
    private LocalDate incomeDate;
    private PaymentMode paymentMode;
    private String referenceNumber;
    private String donorPanTaxId;
    private String remarks;
}
