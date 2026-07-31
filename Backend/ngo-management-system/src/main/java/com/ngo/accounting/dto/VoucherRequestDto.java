package com.ngo.accounting.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.ngo.accounting.enums.VoucherType;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VoucherRequestDto {
    private String voucherNumber;
    private VoucherType voucherType;
    private LocalDate voucherDate;
    private String referenceNo;
    private String narration;
    private BigDecimal totalAmount;
    private String createdBy;
    private List<VoucherItemDto> items;
}
