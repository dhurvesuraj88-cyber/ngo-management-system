package com.ngo.beneficiary.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.beneficiary.entity.SupportStatus;
import com.ngo.beneficiary.entity.SupportType;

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
public class SupportHistoryResponse {

    private Long supportId;

    private Long beneficiaryId;

    private SupportType supportType;

    private LocalDate supportDate;

    private BigDecimal amount;

    private String description;

    private String providedBy;

    private SupportStatus supportStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
