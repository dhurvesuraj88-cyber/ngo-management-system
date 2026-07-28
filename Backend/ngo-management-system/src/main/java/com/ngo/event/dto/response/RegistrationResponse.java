package com.ngo.event.dto.response;

import com.ngo.event.entity.enums.Gender;
import com.ngo.event.entity.enums.RegistrationStatus;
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
public class RegistrationResponse {

    private Long id;

    private Long eventId;

    private String participantName;

    private String email;

    private String phone;

    private Gender gender;

    private Integer age;

    private String organization;

    private LocalDate registrationDate;

    private RegistrationStatus registrationStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
