package com.ngo.profile.dto.request;

import com.ngo.profile.entity.enums.NgoStatus;
import com.ngo.profile.entity.enums.NgoType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateNgoRequest {

    @Size(max = 255)
    private String ngoName;

    @Size(max = 100)
    private String shortName;

    @Size(max = 50)
    private String ngoCode;

    private NgoType ngoType;

    @PastOrPresent
    private LocalDate establishedDate;

    private String mission;

    private String vision;

    private String about;

    @Size(max = 255)
    private String website;

    @Email
    private String email;

    @Pattern(regexp = "^[0-9]{10,15}$")
    private String mobile;

    @Pattern(regexp = "^[0-9]{10,15}$")
    private String alternateMobile;

    private String logo;

    private String address;

    private String state;

    private String district;

    private String city;

    @Pattern(regexp = "^[0-9]{6}$")
    private String pincode;

    private NgoStatus status;
}