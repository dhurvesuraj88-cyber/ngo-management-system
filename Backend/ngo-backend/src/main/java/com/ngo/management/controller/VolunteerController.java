package com.ngo.management.controller;

import com.ngo.management.model.Volunteer;
import com.ngo.management.repository.VolunteerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/volunteers")
@CrossOrigin(origins = "*")
public class VolunteerController {

    private final VolunteerRepository volunteerRepo;

    public VolunteerController(VolunteerRepository volunteerRepo) {
        this.volunteerRepo = volunteerRepo;
    }

    @GetMapping
    public List<Volunteer> getAllVolunteers(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String availability,
            @RequestParam(required = false) String status) {
        return volunteerRepo.findAll().stream()
                .filter(v -> search == null || search.trim().isEmpty() ||
                        (v.getName() != null && v.getName().toLowerCase().contains(search.toLowerCase())) ||
                        (v.getEmail() != null && v.getEmail().toLowerCase().contains(search.toLowerCase())) ||
                        (v.getSkills() != null && v.getSkills().toLowerCase().contains(search.toLowerCase())))
                .filter(v -> availability == null || availability.trim().isEmpty() || "All".equalsIgnoreCase(availability) || (v.getAvailability() != null && v.getAvailability().equalsIgnoreCase(availability)))
                .filter(v -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (v.getStatus() != null && v.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Volunteer> getVolunteerById(@PathVariable Long id) {
        return volunteerRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Volunteer createVolunteer(@RequestBody Volunteer volunteer) {
        if (volunteer.getJoinedDate() == null) volunteer.setJoinedDate(LocalDate.now());
        if (volunteer.getHoursContributed() == null) volunteer.setHoursContributed(0);
        if (volunteer.getStatus() == null) volunteer.setStatus("Active");
        if (volunteer.getPerformance() == null) volunteer.setPerformance("Good");
        if (volunteer.getIsCertificateIssued() == null) volunteer.setIsCertificateIssued(true);
        if (volunteer.getCertificateNumber() == null) {
            volunteer.setCertificateNumber("VOL-CERT-2026-" + String.format("%04d", (int)(Math.random() * 9000 + 1000)));
        }
        if (volunteer.getCertificateUrl() == null && volunteer.getName() != null) {
            String safeName = volunteer.getName().replaceAll("[^a-zA-Z0-9]", "_");
            volunteer.setCertificateUrl("https://sanwaad.org/certificates/volunteer_" + safeName + ".pdf");
        }
        return volunteerRepo.save(volunteer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Volunteer> updateVolunteer(@PathVariable Long id, @RequestBody Volunteer updated) {
        return volunteerRepo.findById(id).map(v -> {
            v.setName(updated.getName());
            v.setEmail(updated.getEmail());
            v.setPhone(updated.getPhone());
            v.setSkills(updated.getSkills());
            v.setAvailability(updated.getAvailability());
            v.setHoursContributed(updated.getHoursContributed());
            v.setAssignedProject(updated.getAssignedProject());
            v.setStatus(updated.getStatus());
            v.setPerformance(updated.getPerformance());
            v.setCertificateNumber(updated.getCertificateNumber());
            v.setCertificateUrl(updated.getCertificateUrl());
            v.setIsCertificateIssued(updated.getIsCertificateIssued());
            return ResponseEntity.ok(volunteerRepo.save(v));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVolunteer(@PathVariable Long id) {
        if (volunteerRepo.existsById(id)) {
            volunteerRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
