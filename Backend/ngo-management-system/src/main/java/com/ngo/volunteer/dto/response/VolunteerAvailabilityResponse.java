package com.ngo.volunteer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerAvailabilityResponse {

    private Long availabilityId;

    private Long volunteerId;

    private String dayOfWeek;

    private LocalTime availableFrom;

    private LocalTime availableTo;

    private String availabilityStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}