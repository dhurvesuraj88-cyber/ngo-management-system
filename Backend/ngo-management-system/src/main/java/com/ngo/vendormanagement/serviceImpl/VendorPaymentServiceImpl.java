package com.ngo.vendormanagement.serviceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ngo.vendormanagement.dto.request.VendorPaymentRequest;
import com.ngo.vendormanagement.dto.response.VendorPaymentResponse;
import com.ngo.vendormanagement.entity.PaymentStatus;
import com.ngo.vendormanagement.entity.VendorPayment;
import com.ngo.vendormanagement.repository.VendorPaymentRepository;
import com.ngo.vendormanagement.service.VendorPaymentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VendorPaymentServiceImpl implements VendorPaymentService {

    private final VendorPaymentRepository vendorPaymentRepository;

    @Override
    public VendorPaymentResponse createPayment(VendorPaymentRequest request) {

        if (vendorPaymentRepository.existsByPaymentReference(request.getPaymentReference())) {
            throw new RuntimeException("Payment Reference already exists.");
        }

        VendorPayment payment = new VendorPayment();

        BeanUtils.copyProperties(request, payment);

        payment.setPaymentStatus(
                PaymentStatus.valueOf(request.getPaymentStatus().toUpperCase()));

        VendorPayment savedPayment = vendorPaymentRepository.save(payment);

        return mapToResponse(savedPayment);
    }

    @Override
    public VendorPaymentResponse updatePayment(Long paymentId,
                                               VendorPaymentRequest request) {

        VendorPayment payment = vendorPaymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Vendor Payment not found."));

        BeanUtils.copyProperties(request, payment,
                "paymentId", "createdAt");

        payment.setPaymentStatus(
                PaymentStatus.valueOf(request.getPaymentStatus().toUpperCase()));

        VendorPayment updatedPayment = vendorPaymentRepository.save(payment);

        return mapToResponse(updatedPayment);
    }

    @Override
    public VendorPaymentResponse getPaymentById(Long paymentId) {

        VendorPayment payment = vendorPaymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Vendor Payment not found."));

        return mapToResponse(payment);
    }

    @Override
    public List<VendorPaymentResponse> getAllPayments() {

        return vendorPaymentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VendorPaymentResponse> getPaymentsByVendor(Long vendorId) {

        return vendorPaymentRepository.findByVendorId(vendorId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VendorPaymentResponse> getPaymentsByBill(Long billId) {

        return vendorPaymentRepository.findByBillId(billId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deletePayment(Long paymentId) {

        VendorPayment payment = vendorPaymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Vendor Payment not found."));

        vendorPaymentRepository.delete(payment);
    }

    /**
     * Convert Entity to Response DTO
     */
    private VendorPaymentResponse mapToResponse(VendorPayment payment) {

        VendorPaymentResponse response = new VendorPaymentResponse();

        BeanUtils.copyProperties(payment, response);

        response.setPaymentStatus(payment.getPaymentStatus().name());

        return response;
    }
}