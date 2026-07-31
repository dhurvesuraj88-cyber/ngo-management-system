package com.ngo.accounting.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CashBookEntryDto {
    private LocalDate date;
    private String voucherNumber;
    private String voucherType;
    private String particular;
    private String bankAccountName;
    private BigDecimal debitAmount;  // Cash Receipts
    private BigDecimal creditAmount; // Cash Payments
    private BigDecimal runningBalance;
}
