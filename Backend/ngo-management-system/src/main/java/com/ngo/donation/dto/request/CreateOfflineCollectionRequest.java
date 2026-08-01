package com.ngo.donation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Manual collection details for an offline donation. Nested inside
 * {@link CreateDonationRequest}/{@link UpdateDonationRequest} — required
 * when {@code donationType == OFFLINE}.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOfflineCollectionRequest {

    @NotNull(message = "Collection date is required")
    private LocalDate collectionDate;

    @NotBlank(message = "Collector name is required")
    private String collectorName;

    private Long branchId;

    private String remarks;
}
