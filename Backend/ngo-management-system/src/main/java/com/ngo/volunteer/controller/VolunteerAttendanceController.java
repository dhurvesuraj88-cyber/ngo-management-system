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

import com.ngo.volunteer.dto.request.VolunteerAttendanceRequest;
import com.ngo.volunteer.dto.response.VolunteerAttendanceResponse;
import com.ngo.volunteer.service.VolunteerAttendanceService;

@RestController
@RequestMapping("/api/volunteer-attendance")
public class VolunteerAttendanceController {

    private final VolunteerAttendanceService service;

    public VolunteerAttendanceController(
            VolunteerAttendanceService service) {

        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VolunteerAttendanceResponse> createAttendance(
            @RequestBody VolunteerAttendanceRequest request) {

        return ResponseEntity.ok(
                service.createAttendance(request));
    }

    @GetMapping("/{attendanceId}")
    public ResponseEntity<VolunteerAttendanceResponse> getAttendanceById(
            @PathVariable Long attendanceId) {

        return ResponseEntity.ok(
                service.getAttendanceById(attendanceId));
    }

    @GetMapping
    public ResponseEntity<List<VolunteerAttendanceResponse>> getAllAttendance() {

        return ResponseEntity.ok(
                service.getAllAttendance());
    }

    @GetMapping("/volunteer/{volunteerId}")
    public ResponseEntity<List<VolunteerAttendanceResponse>>
    getAttendanceByVolunteerId(
            @PathVariable Long volunteerId) {

        return ResponseEntity.ok(
                service.getAttendanceByVolunteerId(volunteerId));
    }

    @PutMapping("/{attendanceId}")
    public ResponseEntity<VolunteerAttendanceResponse> updateAttendance(
            @PathVariable Long attendanceId,
            @RequestBody VolunteerAttendanceRequest request) {

        return ResponseEntity.ok(
                service.updateAttendance(attendanceId, request));
    }

    @DeleteMapping("/{attendanceId}")
    public ResponseEntity<String> deleteAttendance(
            @PathVariable Long attendanceId) {

        service.deleteAttendance(attendanceId);

        return ResponseEntity.ok(
                "Volunteer Attendance Deleted Successfully");
    }

}