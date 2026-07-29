package com.ngo.volunteer.controller;



import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.volunteer.dto.request.VolunteerAvailabilityRequest;
import com.ngo.volunteer.dto.response.VolunteerAvailabilityResponse;
import com.ngo.volunteer.service.VolunteerAvailabilityService;

@RestController
@RequestMapping("/api/volunteer-availability")
public class VolunteerAvailabilityController {

    private final VolunteerAvailabilityService service;

    public VolunteerAvailabilityController(
            VolunteerAvailabilityService service) {

        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VolunteerAvailabilityResponse> create(
            @RequestBody VolunteerAvailabilityRequest request) {

        return ResponseEntity.ok(
                service.createAvailability(request));
    }

    @GetMapping("/{availabilityId}")
    public ResponseEntity<VolunteerAvailabilityResponse> getById(
            @PathVariable Long availabilityId) {

        return ResponseEntity.ok(
                service.getAvailabilityById(availabilityId));
    }

    @GetMapping
    public ResponseEntity<List<VolunteerAvailabilityResponse>> getAll() {

        return ResponseEntity.ok(
                service.getAllAvailability());
    }

    @GetMapping("/volunteer/{volunteerId}")
    public ResponseEntity<List<VolunteerAvailabilityResponse>>
    getByVolunteerId(
            @PathVariable Long volunteerId) {

        return ResponseEntity.ok(
                service.getByVolunteerId(volunteerId));
    }

    @PutMapping("/{availabilityId}")
    public ResponseEntity<VolunteerAvailabilityResponse> update(
            @PathVariable Long availabilityId,
            @RequestBody VolunteerAvailabilityRequest request) {

        return ResponseEntity.ok(
                service.updateAvailability(
                        availabilityId,
                        request));
    }

    @DeleteMapping("/{availabilityId}")
    public ResponseEntity<String> delete(
            @PathVariable Long availabilityId) {

        service.deleteAvailability(availabilityId);

        return ResponseEntity.ok(
                "Volunteer Availability Deleted Successfully");
    }

}