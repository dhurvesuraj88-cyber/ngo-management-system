package com.ngo.volunteer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerAvailabilityRequest {

    private Long volunteerId;

    private String dayOfWeek;

    private LocalTime availableFrom;

    private LocalTime availableTo;

    private String availabilityStatus;

    private String remarks;

}