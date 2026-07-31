package com.ngo.csr.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.csr.entity.CsrEmployeeVolunteer;
import com.ngo.csr.service.CsrEmployeeVolunteerService;

@RestController
@RequestMapping("/api/csr/volunteers")
@CrossOrigin("*")
public class CsrEmployeeVolunteerController {

    private final CsrEmployeeVolunteerService service;

    public CsrEmployeeVolunteerController(CsrEmployeeVolunteerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CsrEmployeeVolunteer> addVolunteer(@RequestBody CsrEmployeeVolunteer volunteer) {
        return new ResponseEntity<>(service.addVolunteer(volunteer), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CsrEmployeeVolunteer>> getAllVolunteers() {
        return ResponseEntity.ok(service.getAllVolunteers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CsrEmployeeVolunteer> getVolunteerById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getVolunteerById(id));
    }

    @GetMapping("/partner/{partnerId}")
    public ResponseEntity<List<CsrEmployeeVolunteer>> getVolunteersByPartnerId(@PathVariable Long partnerId) {
        return ResponseEntity.ok(service.getVolunteersByPartnerId(partnerId));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<CsrEmployeeVolunteer>> getVolunteersByProjectId(@PathVariable Long projectId) {
        return ResponseEntity.ok(service.getVolunteersByProjectId(projectId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CsrEmployeeVolunteer> updateVolunteer(@PathVariable Long id, @RequestBody CsrEmployeeVolunteer volunteer) {
        return ResponseEntity.ok(service.updateVolunteer(id, volunteer));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVolunteer(@PathVariable Long id) {
        service.deleteVolunteer(id);
        return ResponseEntity.ok("CSR Volunteer deleted successfully.");
    }
}
