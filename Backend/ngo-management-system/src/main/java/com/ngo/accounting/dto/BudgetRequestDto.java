package com.ngo.accounting.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetRequestDto {
    private String fiscalYear;
    private String budgetTitle;
    private String projectName;
    private Long chartOfAccountId;
    private BigDecimal allocatedAmount;
    private LocalDate startDate;
    private LocalDate endDate;
}
