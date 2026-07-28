package com.ngo.donormanagment.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.donormanagment.dto.DonationFrequencyRequest;
import com.ngo.donormanagment.dto.DonationFrequencyResponse;
import com.ngo.donormanagment.service.DonationFrequencyService;

@RestController
@RequestMapping("/api/donation-frequency")
public class DonationFrequencyController {

    private final DonationFrequencyService service;

    public DonationFrequencyController(DonationFrequencyService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DonationFrequencyResponse> create(
            @RequestBody DonationFrequencyRequest request) {

        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DonationFrequencyResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DonationFrequencyResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DonationFrequencyResponse> update(
            @PathVariable Long id,
            @RequestBody DonationFrequencyRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Donation Frequency Deleted Successfully");
    }
}