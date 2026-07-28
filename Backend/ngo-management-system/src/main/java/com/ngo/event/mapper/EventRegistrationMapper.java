package com.ngo.event.mapper;

import com.ngo.event.dto.request.CreateRegistrationRequest;
import com.ngo.event.dto.request.UpdateRegistrationRequest;
import com.ngo.event.dto.response.RegistrationResponse;
import com.ngo.event.entity.EventRegistration;
import com.ngo.event.entity.enums.RegistrationStatus;
import org.springframework.stereotype.Component;

@Component
public class EventRegistrationMapper {

    public EventRegistration toEntity(CreateRegistrationRequest request) {

        if (request == null) {
            return null;
        }

        return EventRegistration.builder()
                .participantName(request.getParticipantName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .gender(request.getGender())
                .age(request.getAge())
                .organization(request.getOrganization())
                .registrationDate(request.getRegistrationDate())
                .registrationStatus(request.getRegistrationStatus() != null
                        ? request.getRegistrationStatus() : RegistrationStatus.REGISTERED)
                .remarks(request.getRemarks())
                .build();
    }

    public void updateEntity(UpdateRegistrationRequest request, EventRegistration entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getParticipantName() != null) {
            entity.setParticipantName(request.getParticipantName());
        }
        if (request.getEmail() != null) {
            entity.setEmail(request.getEmail());
        }
        if (request.getPhone() != null) {
            entity.setPhone(request.getPhone());
        }
        if (request.getGender() != null) {
            entity.setGender(request.getGender());
        }
        if (request.getAge() != null) {
            entity.setAge(request.getAge());
        }
        if (request.getOrganization() != null) {
            entity.setOrganization(request.getOrganization());
        }
        if (request.getRegistrationDate() != null) {
            entity.setRegistrationDate(request.getRegistrationDate());
        }
        if (request.getRegistrationStatus() != null) {
            entity.setRegistrationStatus(request.getRegistrationStatus());
        }
        if (request.getRemarks() != null) {
            entity.setRemarks(request.getRemarks());
        }
    }

    public RegistrationResponse toResponse(EventRegistration entity) {

        if (entity == null) {
            return null;
        }

        return RegistrationResponse.builder()
                .id(entity.getId())
                .eventId(entity.getEvent() != null ? entity.getEvent().getId() : null)
                .participantName(entity.getParticipantName())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .gender(entity.getGender())
                .age(entity.getAge())
                .organization(entity.getOrganization())
                .registrationDate(entity.getRegistrationDate())
                .registrationStatus(entity.getRegistrationStatus())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
