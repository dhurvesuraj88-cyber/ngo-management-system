package com.ngo.donation.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Donation80GReceiptResponse {

    private Long id;

    private String receiptNumber;

    private String donorPan;

    private String organizationPan;

    private String registration80GNumber;

    private LocalDate issueDate;

    private String filePath;

    private LocalDateTime emailedAt;

    private LocalDateTime createdAt;
}
