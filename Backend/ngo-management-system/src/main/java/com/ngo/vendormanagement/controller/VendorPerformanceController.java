package com.ngo.vendormanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.vendormanagement.dto.request.VendorPerformanceRequest;
import com.ngo.vendormanagement.dto.response.VendorPerformanceResponse;
import com.ngo.vendormanagement.service.VendorPerformanceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/vendor-performance")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VendorPerformanceController {

    private final VendorPerformanceService service;

    @PostMapping
    public VendorPerformanceResponse create(@Valid @RequestBody VendorPerformanceRequest request) {
        return service.createPerformance(request);
    }

    @PutMapping("/{id}")
    public VendorPerformanceResponse update(@PathVariable Long id,
                                            @Valid @RequestBody VendorPerformanceRequest request) {
        return service.updatePerformance(id, request);
    }

    @GetMapping("/{id}")
    public VendorPerformanceResponse getById(@PathVariable Long id) {
        return service.getPerformanceById(id);
    }

    @GetMapping
    public List<VendorPerformanceResponse> getAll() {
        return service.getAllPerformance();
    }

    @GetMapping("/vendor/{vendorId}")
    public List<VendorPerformanceResponse> getByVendor(@PathVariable Long vendorId) {
        return service.getPerformanceByVendor(vendorId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deletePerformance(id);
        return "Vendor Performance deleted successfully.";
    }
}