package com.ngo.donormanagment.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.donormanagment.dto.DonorHistoryRequest;
import com.ngo.donormanagment.dto.DonorHistoryResponse;
import com.ngo.donormanagment.service.DonorHistoryService;

@RestController
@RequestMapping("/api/donor-history")
public class DonorHistoryController {

    private final DonorHistoryService service;

    public DonorHistoryController(DonorHistoryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DonorHistoryResponse> create(
            @RequestBody DonorHistoryRequest request) {

        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DonorHistoryResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DonorHistoryResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DonorHistoryResponse> update(
            @PathVariable Long id,
            @RequestBody DonorHistoryRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Donor History Deleted Successfully");
    }
}