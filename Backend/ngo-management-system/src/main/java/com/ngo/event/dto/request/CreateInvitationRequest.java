package com.ngo.event.dto.request;

import com.ngo.event.entity.enums.InvitationStatus;
import jakarta.validation.constraints.Email;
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
public class CreateInvitationRequest {

    @NotBlank(message = "Participant name is required")
    @Size(max = 150)
    private String participantName;

    @NotBlank(message = "Participant email is required")
    @Email(message = "Invalid participant email")
    private String participantEmail;

    @Pattern(regexp = "^[0-9]{10,15}$", message = "Invalid participant phone number")
    private String participantPhone;

    private InvitationStatus invitationStatus;

    private LocalDate invitationDate;

    private LocalDate responseDate;

    private String remarks;
}
