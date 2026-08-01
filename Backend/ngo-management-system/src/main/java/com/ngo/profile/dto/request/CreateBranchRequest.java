package com.ngo.profile.dto.request;

import com.ngo.profile.entity.enums.BranchType;
import com.ngo.profile.entity.enums.RecordStatus;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateBranchRequest {

    @NotBlank(message = "Branch name is required")
    private String branchName;

    @NotBlank(message = "Branch code is required")
    private String branchCode;


    @NotNull(message = "Branch type is required")
    private BranchType branchType;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "State is required")
    private String state;

    private String district;

    @NotBlank(message = "City is required")
    private String city;

    @Pattern(regexp = "^[0-9]{6}$", message = "Invalid pincode")
    private String pincode;

    @NotBlank(message = "Contact person is required")
    private String contactPerson;

    @Email(message = "Invalid email")
    private String email;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid phone number")
    private String phone;

    private RecordStatus status;
}