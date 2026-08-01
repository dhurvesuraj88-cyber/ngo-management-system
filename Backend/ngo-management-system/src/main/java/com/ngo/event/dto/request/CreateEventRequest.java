package com.ngo.event.dto.request;

import com.ngo.event.entity.enums.EventStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateEventRequest {

    @NotBlank(message = "Event code is required")
    @Size(max = 50)
    private String eventCode;

    @NotBlank(message = "Event name is required")
    @Size(max = 255)
    private String eventName;

    private String eventDescription;

    @Size(max = 100)
    private String eventCategory;

    @Size(max = 100)
    private String eventType;

    @NotBlank(message = "Organizer name is required")
    @Size(max = 150)
    private String organizerName;

    @NotBlank(message = "Organizer email is required")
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

    @NotNull(message = "Start date is required")
    @FutureOrPresent(message = "Start date cannot be in the past")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private LocalDate registrationDeadline;

    @Positive(message = "Maximum participants must be positive")
    private Integer maximumParticipants;

    private EventStatus eventStatus;

    private String remarks;
}
