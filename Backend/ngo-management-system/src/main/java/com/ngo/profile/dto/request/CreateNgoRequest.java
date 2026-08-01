package com.ngo.profile.dto.request;

import com.ngo.profile.entity.enums.NgoType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateNgoRequest {

    @NotBlank(message = "NGO name is required")
    @Size(max = 255)
    private String ngoName;

    @Size(max = 100)
    private String shortName;

    @NotBlank(message = "NGO code is required")
    @Size(max = 50)
    private String ngoCode;

    @NotNull(message = "NGO type is required")
    private NgoType ngoType;

    @NotNull(message = "Established date is required")
    @PastOrPresent
    private LocalDate establishedDate;

    private String mission;

    private String vision;

    private String about;

    @Size(max = 255)
    private String website;

    @NotBlank(message = "Email is required")
    @Email
    private String email;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid mobile number")
    private String mobile;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid alternate mobile number")
    private String alternateMobile;

    private String logo;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "State is required")
    private String state;

    private String district;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "Pincode is required")
    @Pattern(regexp = "^[0-9]{6}$", message = "Invalid pincode")
    private String pincode;
}