package com.ngo.donation.dto.response;

import com.ngo.donation.entity.enums.DonationReportType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonationReportResponse {

    private DonationReportType reportType;

    private LocalDate fromDate;

    private LocalDate toDate;

    private List<ReportRow> rows;

    private long grandTotalCount;

    private BigDecimal grandTotalAmount;
}
