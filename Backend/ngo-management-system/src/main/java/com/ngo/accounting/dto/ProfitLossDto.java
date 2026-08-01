package com.ngo.accounting.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfitLossDto {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StatementRow {
        private String category;
        private String accountName;
        private BigDecimal amount;
    }

    private List<StatementRow> incomeRows;
    private List<StatementRow> expenseRows;
    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
    private BigDecimal netSurplusOrDeficit;
}
