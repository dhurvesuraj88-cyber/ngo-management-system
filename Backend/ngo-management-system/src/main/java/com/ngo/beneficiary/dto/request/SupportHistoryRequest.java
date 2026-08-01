package com.ngo.beneficiary.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.ngo.beneficiary.entity.SupportStatus;
import com.ngo.beneficiary.entity.SupportType;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupportHistoryRequest {

    @NotNull(message = "Beneficiary ID is required")
    private Long beneficiaryId;

    @NotNull(message = "SupportType is required")
    private SupportType supportType;

    private LocalDate supportDate;

    private BigDecimal amount;

    private String description;

    private String providedBy;

    private SupportStatus supportStatus;

    private String remarks;
}
