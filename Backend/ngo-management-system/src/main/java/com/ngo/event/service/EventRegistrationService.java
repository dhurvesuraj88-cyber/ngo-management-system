package com.ngo.event.service;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateRegistrationRequest;
import com.ngo.event.dto.request.UpdateRegistrationRequest;
import com.ngo.event.dto.response.RegistrationResponse;
import com.ngo.event.entity.enums.RegistrationStatus;
import org.springframework.data.domain.Pageable;

public interface EventRegistrationService {

    RegistrationResponse createRegistration(Long eventId, CreateRegistrationRequest request);

    RegistrationResponse updateRegistration(Long eventId, Long registrationId, UpdateRegistrationRequest request);

    RegistrationResponse getRegistration(Long eventId, Long registrationId);

    PageResponse<RegistrationResponse> getAllRegistrations(Long eventId, RegistrationStatus registrationStatus, Pageable pageable);

    void deleteRegistration(Long eventId, Long registrationId);
}
