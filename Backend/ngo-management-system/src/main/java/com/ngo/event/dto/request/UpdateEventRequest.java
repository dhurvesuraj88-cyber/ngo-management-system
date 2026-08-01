package com.ngo.event.dto.request;

import com.ngo.event.entity.enums.EventStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateEventRequest {

    @Size(max = 50)
    private String eventCode;

    @Size(max = 255)
    private String eventName;

    private String eventDescription;

    @Size(max = 100)
    private String eventCategory;

    @Size(max = 100)
    private String eventType;

    @Size(max = 150)
    private String organizerName;

    @Email(message = "Invalid organizer email")
    private String organizerEmail;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid organizer phone number")
    private String organizerPhone;

    @Size(max = 255)
    private String venueName;

    private String venueAddress;

    @Size(max = 100)
    private String city;

    @Size(max = 100)
    private String state;

    @Size(max = 100)
    private String country;

    @Pattern(regexp = "^[0-9]{4,10}$", message = "Invalid postal code")
    private String postalCode;

    private LocalDate startDate;

    private LocalDate endDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private LocalDate registrationDeadline;

    @Positive(message = "Maximum participants must be positive")
    private Integer maximumParticipants;

    private EventStatus eventStatus;

    private String remarks;
}
