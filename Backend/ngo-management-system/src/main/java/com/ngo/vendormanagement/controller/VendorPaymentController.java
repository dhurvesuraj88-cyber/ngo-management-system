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

import com.ngo.vendormanagement.dto.request.VendorPaymentRequest;
import com.ngo.vendormanagement.dto.response.VendorPaymentResponse;
import com.ngo.vendormanagement.service.VendorPaymentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/vendor-payments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VendorPaymentController {

    private final VendorPaymentService service;

    @PostMapping
    public VendorPaymentResponse create(@Valid @RequestBody VendorPaymentRequest request) {
        return service.createPayment(request);
    }

    @PutMapping("/{id}")
    public VendorPaymentResponse update(@PathVariable Long id,
                                        @Valid @RequestBody VendorPaymentRequest request) {
        return service.updatePayment(id, request);
    }

    @GetMapping("/{id}")
    public VendorPaymentResponse getById(@PathVariable Long id) {
        return service.getPaymentById(id);
    }

    @GetMapping
    public List<VendorPaymentResponse> getAll() {
        return service.getAllPayments();
    }

    @GetMapping("/vendor/{vendorId}")
    public List<VendorPaymentResponse> getByVendor(@PathVariable Long vendorId) {
        return service.getPaymentsByVendor(vendorId);
    }

    @GetMapping("/bill/{billId}")
    public List<VendorPaymentResponse> getByBill(@PathVariable Long billId) {
        return service.getPaymentsByBill(billId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deletePayment(id);
        return "Vendor payment deleted successfully.";
    }
}