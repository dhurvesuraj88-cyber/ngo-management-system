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

import com.ngo.volunteer.dto.request.VolunteerCertificateRequest;
import com.ngo.volunteer.dto.response.VolunteerCertificateResponse;
import com.ngo.volunteer.service.VolunteerCertificateService;

@RestController
@RequestMapping("/api/volunteer-certificates")
public class VolunteerCertificateController {

    private final VolunteerCertificateService service;

    public VolunteerCertificateController(
            VolunteerCertificateService service) {

        this.service = service;
    }

    // Create Certificate
    @PostMapping
    public ResponseEntity<VolunteerCertificateResponse> createCertificate(
            @RequestBody VolunteerCertificateRequest request) {

        return ResponseEntity.ok(
                service.createCertificate(request));
    }

    // Get Certificate By Id
    @GetMapping("/{certificateId}")
    public ResponseEntity<VolunteerCertificateResponse> getCertificateById(
            @PathVariable Long certificateId) {

        return ResponseEntity.ok(
                service.getCertificateById(certificateId));
    }

    // Get All Certificates
    @GetMapping
    public ResponseEntity<List<VolunteerCertificateResponse>> getAllCertificates() {

        return ResponseEntity.ok(
                service.getAllCertificates());
    }

    // Get Certificates By Volunteer Id
    @GetMapping("/volunteer/{volunteerId}")
    public ResponseEntity<List<VolunteerCertificateResponse>>
    getCertificatesByVolunteerId(
            @PathVariable Long volunteerId) {

        return ResponseEntity.ok(
                service.getCertificatesByVolunteerId(volunteerId));
    }

    // Update Certificate
    @PutMapping("/{certificateId}")
    public ResponseEntity<VolunteerCertificateResponse> updateCertificate(
            @PathVariable Long certificateId,
            @RequestBody VolunteerCertificateRequest request) {

        return ResponseEntity.ok(
                service.updateCertificate(certificateId, request));
    }

    // Delete Certificate
    @DeleteMapping("/{certificateId}")
    public ResponseEntity<String> deleteCertificate(
            @PathVariable Long certificateId) {

        service.deleteCertificate(certificateId);

        return ResponseEntity.ok(
                "Volunteer Certificate Deleted Successfully");
    }
}