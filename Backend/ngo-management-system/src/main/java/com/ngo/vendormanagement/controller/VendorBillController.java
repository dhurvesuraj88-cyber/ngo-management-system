package com.ngo.vendormanagement.controller;


import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.vendormanagement.dto.request.VendorBillRequest;
import com.ngo.vendormanagement.dto.response.VendorBillResponse;
import com.ngo.vendormanagement.service.VendorBillService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/vendor-bills")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VendorBillController {

    private final VendorBillService vendorBillService;

    // Create Vendor Bill
    @PostMapping
    public VendorBillResponse createVendorBill(
            @Valid @RequestBody VendorBillRequest request) {
        return vendorBillService.createVendorBill(request);
    }

    // Update Vendor Bill
    @PutMapping("/{billId}")
    public VendorBillResponse updateVendorBill(
            @PathVariable Long billId,
            @Valid @RequestBody VendorBillRequest request) {
        return vendorBillService.updateVendorBill(billId, request);
    }

    // Get Bill By ID
    @GetMapping("/{billId}")
    public VendorBillResponse getVendorBillById(@PathVariable Long billId) {
        return vendorBillService.getVendorBillById(billId);
    }

    // Get All Bills
    @GetMapping
    public List<VendorBillResponse> getAllVendorBills() {
        return vendorBillService.getAllVendorBills();
    }

    // Get Bills By Vendor ID
    @GetMapping("/vendor/{vendorId}")
    public List<VendorBillResponse> getBillsByVendorId(
            @PathVariable Long vendorId) {
        return vendorBillService.getBillsByVendorId(vendorId);
    }

    // Get Bills By Status
    @GetMapping("/status/{status}")
    public List<VendorBillResponse> getBillsByStatus(
            @PathVariable String status) {
        return vendorBillService.getBillsByStatus(status);
    }

    // Get Bill By Bill Number
    @GetMapping("/bill-number/{billNumber}")
    public VendorBillResponse getBillByBillNumber(
            @PathVariable String billNumber) {
        return vendorBillService.getBillByBillNumber(billNumber);
    }

    // Search By Invoice Number
    @GetMapping("/invoice")
    public List<VendorBillResponse> searchByInvoiceNumber(
            @RequestParam String invoiceNumber) {
        return vendorBillService.searchByInvoiceNumber(invoiceNumber);
    }

    // Search Bills Between Dates
    @GetMapping("/date-range")
    public List<VendorBillResponse> getBillsBetweenDates(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate) {

        return vendorBillService.getBillsBetweenDates(startDate, endDate);
    }

    // Get Overdue Bills
    @GetMapping("/overdue")
    public List<VendorBillResponse> getOverdueBills() {
        return vendorBillService.getOverdueBills();
    }

    // Delete Bill
    @DeleteMapping("/{billId}")
    public String deleteVendorBill(@PathVariable Long billId) {

        vendorBillService.deleteVendorBill(billId);

        return "Vendor Bill deleted successfully.";
    }
}