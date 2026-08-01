package com.ngo.beneficiary.dto.response;

import java.time.LocalDateTime;

import com.ngo.beneficiary.entity.EducationStatus;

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
public class EducationDetailsResponse {

    private Long educationId;

    private Long beneficiaryId;

    private String qualification;

    private String institutionName;

    private String fieldOfStudy;

    private Integer yearOfCompletion;

    private Boolean currentlyStudying;

    private EducationStatus educationStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
