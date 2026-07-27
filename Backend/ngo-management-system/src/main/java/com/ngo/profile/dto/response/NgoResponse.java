package com.ngo.profile.dto.response;

import com.ngo.profile.entity.enums.NgoStatus;
import com.ngo.profile.entity.enums.NgoType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NgoResponse {

    private Long id;

    private String ngoCode;

    private String ngoName;

    private String shortName;

    private NgoType ngoType;

    private LocalDate establishedDate;

    private String mission;

    private String vision;

    private String about;

    private String website;

    private String email;

    private String mobile;

    private String alternateMobile;

    private String logo;

    private String address;

    private String state;

    private String district;

    private String city;

    private String pincode;

    private NgoStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}