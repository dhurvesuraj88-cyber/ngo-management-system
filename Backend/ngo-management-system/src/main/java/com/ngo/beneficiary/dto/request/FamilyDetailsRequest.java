package com.ngo.beneficiary.dto.request;



import com.ngo.beneficiary.entity.DependentStatus;

import jakarta.validation.constraints.NotBlank;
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
public class FamilyDetailsRequest {

    @NotNull(message = "Beneficiary ID is required")
    private Long beneficiaryId;

    @NotBlank(message = "FamilyMemberName is required")
    private String familyMemberName;

    @NotBlank(message = "Relation is required")
    private String relation;

    private Integer age;

    private String gender;

    private String occupation;

    private String contactNumber;

    private DependentStatus dependentStatus;

    private String remarks;
}
