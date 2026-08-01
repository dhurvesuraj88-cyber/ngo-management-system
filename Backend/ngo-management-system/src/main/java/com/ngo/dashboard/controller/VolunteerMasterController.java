package com.ngo.dashboard.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ngo.dashboard.entity.VolunteerMaster;
import com.ngo.dashboard.service.VolunteerMasterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/dash/volunteers")
@RequiredArgsConstructor
@Validated
@CrossOrigin("*")
public class VolunteerMasterController {

    private final VolunteerMasterService service;

    @PostMapping
    public ResponseEntity<VolunteerMaster> saveVolunteer(
            @Valid @RequestBody VolunteerMaster volunteer) {

        return new ResponseEntity<>(service.saveVolunteer(volunteer), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<VolunteerMaster>> getAllVolunteers() {

        return ResponseEntity.ok(service.getAllVolunteers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VolunteerMaster> getVolunteerById(@PathVariable Long id) {

        return ResponseEntity.ok(service.getVolunteerById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VolunteerMaster> updateVolunteer(
            @PathVariable Long id,
            @Valid @RequestBody VolunteerMaster volunteer) {

        return ResponseEntity.ok(service.updateVolunteer(id, volunteer));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVolunteer(@PathVariable Long id) {

        service.deleteVolunteer(id);

        return ResponseEntity.ok("Volunteer deleted successfully.");
    }
}