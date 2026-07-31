package com.ngo.accounting.dto;

import java.math.BigDecimal;
import com.ngo.accounting.enums.EntryType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VoucherItemDto {
    private Long accountId;
    private String accountName;
    private EntryType entryType; // DEBIT or CREDIT
    private BigDecimal amount;
    private String particulars;
}
