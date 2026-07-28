package com.ngo.event.dto.request;

import com.ngo.event.entity.enums.Gender;
import com.ngo.event.entity.enums.RegistrationStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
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
public class CreateRegistrationRequest {

    @NotBlank(message = "Participant name is required")
    @Size(max = 150)
    private String participantName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email")
    private String email;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid phone number")
    private String phone;

    private Gender gender;

    @Min(value = 1, message = "Age must be positive")
    @Max(value = 120, message = "Age must be realistic")
    private Integer age;

    @Size(max = 255)
    private String organization;

    private LocalDate registrationDate;

    private RegistrationStatus registrationStatus;

    private String remarks;
}
