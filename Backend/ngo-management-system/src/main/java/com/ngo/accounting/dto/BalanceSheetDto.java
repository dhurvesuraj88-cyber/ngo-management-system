package com.ngo.accounting.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BalanceSheetDto {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BalanceSheetRow {
        private String category;
        private String accountName;
        private BigDecimal amount;
    }

    private List<BalanceSheetRow> assetRows;
    private List<BalanceSheetRow> liabilityRows;
    private List<BalanceSheetRow> equityRows;
    private BigDecimal totalAssets;
    private BigDecimal totalLiabilities;
    private BigDecimal totalEquityNetAssets;
    private BigDecimal totalLiabilitiesAndEquity;
    private boolean isBalanced;
}
