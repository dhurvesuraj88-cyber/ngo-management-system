package com.ngo.donormanagment.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.donormanagment.dto.IndividualDonorRequest;
import com.ngo.donormanagment.dto.IndividualDonorResponse;
import com.ngo.donormanagment.service.IndividualDonorService;

@RestController
@RequestMapping("/api/donors")
public class IndividualDonorController {

    private final IndividualDonorService service;

    public IndividualDonorController(IndividualDonorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<IndividualDonorResponse> createDonor(
            @RequestBody IndividualDonorRequest request) {

        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<IndividualDonorResponse>> getAllDonors() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IndividualDonorResponse> getDonorById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IndividualDonorResponse> updateDonor(
            @PathVariable Long id,
            @RequestBody IndividualDonorRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDonor(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.ok("Donor deleted successfully");
    }
}