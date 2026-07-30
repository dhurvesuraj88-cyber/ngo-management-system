package com.ngo.vendormanagement.controller;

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

import com.ngo.vendormanagement.dto.request.VendorRegistrationRequest;
import com.ngo.vendormanagement.dto.response.VendorRegistrationResponse;
import com.ngo.vendormanagement.service.VendorRegistrationService;

@RestController
@RequestMapping("/api/vendors")
@CrossOrigin(origins = "*")
public class VendorRegistrationController {

    private final VendorRegistrationService vendorService;

    public VendorRegistrationController(VendorRegistrationService vendorService) {
        this.vendorService = vendorService;
    }

    @PostMapping
    public ResponseEntity<VendorRegistrationResponse> createVendor(
            @RequestBody VendorRegistrationRequest request) {

        VendorRegistrationResponse response = vendorService.createVendor(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<VendorRegistrationResponse>> getAllVendors() {

        List<VendorRegistrationResponse> response = vendorService.getAllVendors();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{vendorId}")
    public ResponseEntity<VendorRegistrationResponse> getVendorById(
            @PathVariable Long vendorId) {

        VendorRegistrationResponse response = vendorService.getVendorById(vendorId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{vendorId}")
    public ResponseEntity<VendorRegistrationResponse> updateVendor(
            @PathVariable Long vendorId,
            @RequestBody VendorRegistrationRequest request) {

        VendorRegistrationResponse response =
                vendorService.updateVendor(vendorId, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{vendorId}")
    public ResponseEntity<String> deleteVendor(
            @PathVariable Long vendorId) {

        vendorService.deleteVendor(vendorId);
        return ResponseEntity.ok("Vendor deleted successfully.");
    }

}