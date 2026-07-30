package com.ngo.vendormanagement.serviceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ngo.vendormanagement.dto.request.VendorBillRequest;
import com.ngo.vendormanagement.dto.response.VendorBillResponse;
import com.ngo.vendormanagement.entity.BillStatus;
import com.ngo.vendormanagement.entity.VendorBill;
import com.ngo.vendormanagement.repository.VendorBillRepository;
import com.ngo.vendormanagement.service.VendorBillService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VendorBillServiceImpl implements VendorBillService {

    private final VendorBillRepository vendorBillRepository;

    @Override
    public VendorBillResponse createVendorBill(VendorBillRequest request) {

        if (vendorBillRepository.existsByBillNumber(request.getBillNumber())) {
            throw new RuntimeException("Bill Number already exists.");
        }

        VendorBill vendorBill = new VendorBill();
        BeanUtils.copyProperties(request, vendorBill);
        vendorBill.setStatus(BillStatus.valueOf(request.getStatus().toUpperCase()));

        VendorBill savedBill = vendorBillRepository.save(vendorBill);

        return mapToResponse(savedBill);
    }

    @Override
    public VendorBillResponse updateVendorBill(Long billId, VendorBillRequest request) {

        VendorBill vendorBill = vendorBillRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Vendor Bill not found."));

        BeanUtils.copyProperties(request, vendorBill, "billId", "createdAt");

        vendorBill.setStatus(BillStatus.valueOf(request.getStatus().toUpperCase()));

        VendorBill updatedBill = vendorBillRepository.save(vendorBill);

        return mapToResponse(updatedBill);
    }

    @Override
    public VendorBillResponse getVendorBillById(Long billId) {

        VendorBill vendorBill = vendorBillRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Vendor Bill not found."));

        return mapToResponse(vendorBill);
    }

    @Override
    public List<VendorBillResponse> getAllVendorBills() {

        return vendorBillRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VendorBillResponse> getBillsByVendorId(Long vendorId) {

        return vendorBillRepository.findByVendorId(vendorId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VendorBillResponse> getBillsByStatus(String status) {

        return vendorBillRepository
                .findByStatus(BillStatus.valueOf(status.toUpperCase()))
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VendorBillResponse getBillByBillNumber(String billNumber) {

        VendorBill vendorBill = vendorBillRepository.findByBillNumber(billNumber)
                .orElseThrow(() -> new RuntimeException("Bill not found."));

        return mapToResponse(vendorBill);
    }

    @Override
    public List<VendorBillResponse> searchByInvoiceNumber(String invoiceNumber) {

        return vendorBillRepository
                .findByInvoiceNumberContainingIgnoreCase(invoiceNumber)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VendorBillResponse> getBillsBetweenDates(LocalDate startDate, LocalDate endDate) {

        return vendorBillRepository
                .findByBillDateBetween(startDate, endDate)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VendorBillResponse> getOverdueBills() {

        return vendorBillRepository
                .findByDueDateBefore(LocalDate.now())
                .stream()
                .filter(bill -> bill.getStatus() != BillStatus.PAID)
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteVendorBill(Long billId) {

        VendorBill vendorBill = vendorBillRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Vendor Bill not found."));

        vendorBillRepository.delete(vendorBill);
    }

    /**
     * Convert Entity to Response DTO
     */
    private VendorBillResponse mapToResponse(VendorBill vendorBill) {

        VendorBillResponse response = new VendorBillResponse();

        BeanUtils.copyProperties(vendorBill, response);

        response.setStatus(vendorBill.getStatus().name());

        return response;
    }
}