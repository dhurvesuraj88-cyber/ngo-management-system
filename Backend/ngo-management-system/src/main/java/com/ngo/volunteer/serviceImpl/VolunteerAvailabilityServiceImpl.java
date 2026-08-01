package com.ngo.volunteer.serviceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.volunteer.dto.request.VolunteerAvailabilityRequest;
import com.ngo.volunteer.dto.response.VolunteerAvailabilityResponse;
import com.ngo.volunteer.entity.VolunteerAvailability;
import com.ngo.volunteer.repository.VolunteerAvailabilityRepository;
import com.ngo.volunteer.service.VolunteerAvailabilityService;

@Service
public class VolunteerAvailabilityServiceImpl
        implements VolunteerAvailabilityService {

    private final VolunteerAvailabilityRepository repository;

    public VolunteerAvailabilityServiceImpl(
            VolunteerAvailabilityRepository repository) {

        this.repository = repository;
    }

    @Override
    public VolunteerAvailabilityResponse createAvailability(
            VolunteerAvailabilityRequest request) {

        VolunteerAvailability availability =
                new VolunteerAvailability();

        availability.setVolunteerId(
                request.getVolunteerId());

        availability.setDayOfWeek(
                request.getDayOfWeek());

        availability.setAvailableFrom(
                request.getAvailableFrom());

        availability.setAvailableTo(
                request.getAvailableTo());

        availability.setAvailabilityStatus(
                request.getAvailabilityStatus());

        availability.setRemarks(
                request.getRemarks());

        VolunteerAvailability saved =
                repository.save(availability);

        return mapToResponse(saved);
    }

    @Override
    public VolunteerAvailabilityResponse getAvailabilityById(
            Long availabilityId) {

        VolunteerAvailability availability =
                repository.findById(availabilityId)
                .orElseThrow(() ->
                new RuntimeException(
                "Availability Not Found"));

        return mapToResponse(availability);
    }

    @Override
    public List<VolunteerAvailabilityResponse> getAllAvailability() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VolunteerAvailabilityResponse> getByVolunteerId(
            Long volunteerId) {

        return repository.findByVolunteerId(volunteerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VolunteerAvailabilityResponse updateAvailability(
            Long availabilityId,
            VolunteerAvailabilityRequest request) {

        VolunteerAvailability availability =
                repository.findById(availabilityId)
                .orElseThrow(() ->
                new RuntimeException(
                "Availability Not Found"));

        availability.setVolunteerId(
                request.getVolunteerId());

        availability.setDayOfWeek(
                request.getDayOfWeek());

        availability.setAvailableFrom(
                request.getAvailableFrom());

        availability.setAvailableTo(
                request.getAvailableTo());

        availability.setAvailabilityStatus(
                request.getAvailabilityStatus());

        availability.setRemarks(
                request.getRemarks());

        VolunteerAvailability updated =
                repository.save(availability);

        return mapToResponse(updated);
    }

    @Override
    public void deleteAvailability(Long availabilityId) {

        repository.deleteById(availabilityId);
    }

    private VolunteerAvailabilityResponse mapToResponse(
            VolunteerAvailability data) {

        VolunteerAvailabilityResponse response =
                new VolunteerAvailabilityResponse();

        response.setAvailabilityId(
                data.getAvailabilityId());

        response.setVolunteerId(
                data.getVolunteerId());

        response.setDayOfWeek(
                data.getDayOfWeek());

        response.setAvailableFrom(
                data.getAvailableFrom());

        response.setAvailableTo(
                data.getAvailableTo());

        response.setAvailabilityStatus(
                data.getAvailabilityStatus());

        response.setRemarks(
                data.getRemarks());

        response.setCreatedAt(
                data.getCreatedAt());

        response.setUpdatedAt(
                data.getUpdatedAt());

        return response;
    }

}