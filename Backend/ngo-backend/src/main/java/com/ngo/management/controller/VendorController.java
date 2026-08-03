package com.ngo.management.controller;

import com.ngo.management.model.Vendor;
import com.ngo.management.repository.VendorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/vendors")
@CrossOrigin(origins = "*")
public class VendorController {

    private final VendorRepository vendorRepo;

    public VendorController(VendorRepository vendorRepo) {
        this.vendorRepo = vendorRepo;
    }

    @GetMapping
    public List<Vendor> getAllVendors(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status) {
        return vendorRepo.findAll().stream()
                .filter(v -> search == null || search.trim().isEmpty() ||
                        (v.getName() != null && v.getName().toLowerCase().contains(search.toLowerCase())) ||
                        (v.getCategory() != null && v.getCategory().toLowerCase().contains(search.toLowerCase())) ||
                        (v.getContactPerson() != null && v.getContactPerson().toLowerCase().contains(search.toLowerCase())))
                .filter(v -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (v.getStatus() != null && v.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @PostMapping
    public Vendor createVendor(@RequestBody Vendor vendor) {
        if (vendor.getStatus() == null) vendor.setStatus("Active");
        if (vendor.getVendorCode() == null) {
            vendor.setVendorCode("VND-2026-" + String.format("%03d", (int)(Math.random() * 900 + 100)));
        }
        if (vendor.getPerformanceRating() == null) vendor.setPerformanceRating("Good");
        if (vendor.getPaidAmount() == null) vendor.setPaidAmount(0.0);
        if (vendor.getPendingAmount() == null && vendor.getTotalBillAmount() != null) {
            vendor.setPendingAmount(Math.max(0.0, vendor.getTotalBillAmount() - (vendor.getPaidAmount() != null ? vendor.getPaidAmount() : 0.0)));
        }
        return vendorRepo.save(vendor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vendor> updateVendor(@PathVariable Long id, @RequestBody Vendor updated) {
        return vendorRepo.findById(id).map(v -> {
            v.setName(updated.getName());
            v.setVendorCode(updated.getVendorCode());
            v.setCategory(updated.getCategory());
            v.setContactPerson(updated.getContactPerson());
            v.setPhone(updated.getPhone());
            v.setEmail(updated.getEmail());
            v.setGstNumber(updated.getGstNumber());
            v.setAddress(updated.getAddress());
            v.setStatus(updated.getStatus());
            v.setPoNumber(updated.getPoNumber());
            v.setPoDate(updated.getPoDate());
            v.setPoAmount(updated.getPoAmount());
            v.setPoDetails(updated.getPoDetails());
            v.setPoStatus(updated.getPoStatus());
            v.setInvoiceNumber(updated.getInvoiceNumber());
            v.setTotalBillAmount(updated.getTotalBillAmount());
            v.setPaidAmount(updated.getPaidAmount());
            v.setPendingAmount(updated.getPendingAmount());
            v.setPaymentStatus(updated.getPaymentStatus());
            v.setPaymentMode(updated.getPaymentMode());
            v.setPerformanceRating(updated.getPerformanceRating());
            v.setDeliveryTimeliness(updated.getDeliveryTimeliness());
            v.setQualityScore(updated.getQualityScore());
            return ResponseEntity.ok(vendorRepo.save(v));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVendor(@PathVariable Long id) {
        if (vendorRepo.existsById(id)) {
            vendorRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
