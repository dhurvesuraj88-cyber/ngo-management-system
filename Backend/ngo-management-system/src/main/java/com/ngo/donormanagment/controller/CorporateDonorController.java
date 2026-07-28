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

import com.ngo.donormanagment.dto.CorporateDonorRequest;
import com.ngo.donormanagment.entity.CorporateDonor;
import com.ngo.donormanagment.service.CorporateDonorService;

@RestController
@RequestMapping("/api/corporate-donors")
public class CorporateDonorController {

    private final CorporateDonorService service;

    public CorporateDonorController(CorporateDonorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CorporateDonor> createDonor(
            @RequestBody CorporateDonorRequest request) {

        return ResponseEntity.ok(service.createDonor(request));
    }

    @GetMapping
    public ResponseEntity<List<CorporateDonor>> getAllDonors() {

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CorporateDonor> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CorporateDonor> updateDonor(
            @PathVariable Long id,
            @RequestBody CorporateDonorRequest request) {

        return ResponseEntity.ok(service.updateDonor(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDonor(
            @PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.ok("Corporate Donor Deleted Successfully");
    }

}