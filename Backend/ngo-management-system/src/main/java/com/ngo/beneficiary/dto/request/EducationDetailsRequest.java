package com.ngo.beneficiary.dto.request;



import com.ngo.beneficiary.entity.EducationStatus;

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
public class EducationDetailsRequest {

    @NotNull(message = "Beneficiary ID is required")
    private Long beneficiaryId;

    private String qualification;

    private String institutionName;

    private String fieldOfStudy;

    private Integer yearOfCompletion;

    private Boolean currentlyStudying;

    private EducationStatus educationStatus;

    private String remarks;
}
