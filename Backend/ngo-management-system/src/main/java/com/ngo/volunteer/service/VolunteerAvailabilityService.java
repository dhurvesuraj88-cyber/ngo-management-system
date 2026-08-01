package com.ngo.volunteer.service;

import java.util.List;

import com.ngo.volunteer.dto.request.VolunteerAvailabilityRequest;
import com.ngo.volunteer.dto.response.VolunteerAvailabilityResponse;

 

 

public interface VolunteerAvailabilityService {

    VolunteerAvailabilityResponse createAvailability(
            VolunteerAvailabilityRequest request);

    VolunteerAvailabilityResponse getAvailabilityById(
            Long availabilityId);

    List<VolunteerAvailabilityResponse> getAllAvailability();

    List<VolunteerAvailabilityResponse> getByVolunteerId(
            Long volunteerId);

    VolunteerAvailabilityResponse updateAvailability(
            Long availabilityId,
            VolunteerAvailabilityRequest request);

    void deleteAvailability(Long availabilityId);

}