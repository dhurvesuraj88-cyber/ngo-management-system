package com.ngo.donormanagment.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.donormanagment.dto.DonorCommunicationRequest;
import com.ngo.donormanagment.dto.DonorCommunicationResponse;
import com.ngo.donormanagment.service.DonorCommunicationService;

@RestController
@RequestMapping("/api/donor-communication")
public class DonorCommunicationController {

    private final DonorCommunicationService service;

    public DonorCommunicationController(DonorCommunicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DonorCommunicationResponse> create(
            @RequestBody DonorCommunicationRequest request) {

        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DonorCommunicationResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DonorCommunicationResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DonorCommunicationResponse> update(
            @PathVariable Long id,
            @RequestBody DonorCommunicationRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Communication Deleted Successfully");
    }
}