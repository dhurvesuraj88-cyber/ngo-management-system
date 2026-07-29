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

import com.ngo.volunteer.dto.request.VolunteerPerformanceRequest;
import com.ngo.volunteer.dto.response.VolunteerPerformanceResponse;
import com.ngo.volunteer.service.VolunteerPerformanceService;

@RestController
@RequestMapping("/api/volunteer-performance")
public class VolunteerPerformanceController {

    private final VolunteerPerformanceService service;

    public VolunteerPerformanceController(
            VolunteerPerformanceService service) {

        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VolunteerPerformanceResponse> createPerformance(
            @RequestBody VolunteerPerformanceRequest request) {

        return ResponseEntity.ok(
                service.createPerformance(request));
    }

    @GetMapping("/{performanceId}")
    public ResponseEntity<VolunteerPerformanceResponse> getById(
            @PathVariable Long performanceId) {

        return ResponseEntity.ok(
                service.getPerformanceById(performanceId));
    }

    @GetMapping
    public ResponseEntity<List<VolunteerPerformanceResponse>> getAll() {

        return ResponseEntity.ok(
                service.getAllPerformance());
    }

    @GetMapping("/volunteer/{volunteerId}")
    public ResponseEntity<List<VolunteerPerformanceResponse>>
    getByVolunteerId(
            @PathVariable Long volunteerId) {

        return ResponseEntity.ok(
                service.getByVolunteerId(volunteerId));
    }

    @PutMapping("/{performanceId}")
    public ResponseEntity<VolunteerPerformanceResponse> update(
            @PathVariable Long performanceId,
            @RequestBody VolunteerPerformanceRequest request) {

        return ResponseEntity.ok(
                service.updatePerformance(performanceId, request));
    }

    @DeleteMapping("/{performanceId}")
    public ResponseEntity<String> delete(
            @PathVariable Long performanceId) {

        service.deletePerformance(performanceId);

        return ResponseEntity.ok(
                "Volunteer Performance Deleted Successfully");
    }

}