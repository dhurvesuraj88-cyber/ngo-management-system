package com.ngo.profile.dto.request;

import com.ngo.profile.entity.enums.BranchType;
import com.ngo.profile.entity.enums.RecordStatus;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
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
public class UpdateBranchRequest {

    private String branchName;

    private String branchCode;

    private BranchType branchType;

    private RecordStatus status;

    private String address;

    private String state;

    private String district;

    private String city;

    @Pattern(regexp = "^[0-9]{6}$", message = "Invalid pincode")
    private String pincode;

    private String contactPerson;

    @Email(message = "Invalid email")
    private String email;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid phone number")
    private String phone;

    
}