package com.ngo.donormanagment.controller;

 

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

import com.ngo.donormanagment.dto.DonorSegmentationRequest;
import com.ngo.donormanagment.dto.DonorSegmentationResponse;
import com.ngo.donormanagment.service.DonorSegmentationService;

 
@RestController
@RequestMapping("/api/donor-segmentation")
public class DonorSegmentationController {

    private final DonorSegmentationService service;

    public DonorSegmentationController(
            DonorSegmentationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DonorSegmentationResponse> create(
            @RequestBody DonorSegmentationRequest request) {

        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DonorSegmentationResponse>> getAll() {

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DonorSegmentationResponse> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DonorSegmentationResponse> update(
            @PathVariable Long id,
            @RequestBody DonorSegmentationRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.ok("Donor Segment Deleted Successfully");
    }
}