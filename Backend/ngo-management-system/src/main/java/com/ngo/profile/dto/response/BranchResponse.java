package com.ngo.profile.dto.response;

import java.time.LocalDateTime;

import com.ngo.profile.entity.enums.BranchType;
import com.ngo.profile.entity.enums.RecordStatus;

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
public class BranchResponse {

    private Long id;

    private String branchName;

    private String branchCode;

    private BranchType branchType;


    private String address;

    private String state;

    private String district;

    private String city;

    private String pincode;

    private String contactPerson;

    private String email;

    private String phone;

    private RecordStatus status;

    

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}