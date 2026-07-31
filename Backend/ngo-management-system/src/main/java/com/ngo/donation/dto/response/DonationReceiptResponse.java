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
public class DonationReceiptResponse {

    private Long id;

    private String receiptNumber;

    private LocalDate issueDate;

    private String filePath;

    private LocalDateTime emailedAt;

    private LocalDateTime createdAt;
}
