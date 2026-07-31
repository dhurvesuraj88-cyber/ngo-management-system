package com.ngo.employeemanagement.dto.request;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRequest {

    private String employeeCode;
    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private String gender;
    private LocalDate dateOfBirth;
    private String department;
    private String designation;
    private LocalDate joiningDate;
    private String employmentType;
    private String qualification;
    private String address;
    private String city;
    private String state;
    private String country;
    private String postalCode;
    private String emergencyContactName;
    private String emergencyContactNumber;
    private String status;
    private String remarks;
}