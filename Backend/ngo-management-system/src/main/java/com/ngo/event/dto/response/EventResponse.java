package com.ngo.event.dto.response;

import com.ngo.event.entity.enums.EventStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventResponse {

    private Long id;

    private String eventCode;

    private String eventName;

    private String eventDescription;

    private String eventCategory;

    private String eventType;

    private String organizerName;

    private String organizerEmail;

    private String organizerPhone;

    private String venueName;

    private String venueAddress;

    private String city;

    private String state;

    private String country;

    private String postalCode;

    private LocalDate startDate;

    private LocalDate endDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private LocalDate registrationDeadline;

    private Integer maximumParticipants;

    private EventStatus eventStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
