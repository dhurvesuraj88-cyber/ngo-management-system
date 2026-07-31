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
public class OfflineCollectionResponse {

    private Long id;

    private LocalDate collectionDate;

    private String collectorName;

    private String remarks;

    private Long branchId;

    private String branchName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
