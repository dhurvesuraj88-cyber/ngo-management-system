package com.ngo.beneficiary.dto.response;

import java.time.LocalDateTime;

import com.ngo.beneficiary.entity.DependentStatus;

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
public class FamilyDetailsResponse {

    private Long familyId;

    private Long beneficiaryId;

    private String familyMemberName;

    private String relation;

    private Integer age;

    private String gender;

    private String occupation;

    private String contactNumber;

    private DependentStatus dependentStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
