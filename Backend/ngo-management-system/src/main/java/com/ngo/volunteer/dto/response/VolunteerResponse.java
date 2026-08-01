package com.ngo.volunteer.dto.response;


import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerResponse {


    private Long volunteerId;


    private String firstName;


    private String lastName;


    private String email;


    private String mobile;


    private String gender;


    private String dateOfBirth;


    private String address;


    private String city;


    private String state;


    private String pincode;


    private String education;


    private String occupation;


    private String skills;


    private String availability;


    private String volunteerStatus;


    private LocalDateTime createdAt;


    private LocalDateTime updatedAt;

}