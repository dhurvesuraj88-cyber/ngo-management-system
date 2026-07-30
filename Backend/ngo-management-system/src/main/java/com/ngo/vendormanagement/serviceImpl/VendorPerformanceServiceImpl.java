package com.ngo.vendormanagement.serviceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ngo.vendormanagement.dto.request.VendorPerformanceRequest;
import com.ngo.vendormanagement.dto.response.VendorPerformanceResponse;
import com.ngo.vendormanagement.entity.PerformanceStatus;
import com.ngo.vendormanagement.entity.VendorPerformance;
import com.ngo.vendormanagement.repository.VendorPerformanceRepository;
import com.ngo.vendormanagement.service.VendorPerformanceService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VendorPerformanceServiceImpl implements VendorPerformanceService {

    private final VendorPerformanceRepository vendorPerformanceRepository;

    @Override
    public VendorPerformanceResponse createPerformance(VendorPerformanceRequest request) {

        VendorPerformance performance = new VendorPerformance();

        BeanUtils.copyProperties(request, performance);

        performance.setStatus(
                PerformanceStatus.valueOf(request.getStatus().toUpperCase()));

        VendorPerformance savedPerformance =
                vendorPerformanceRepository.save(performance);

        return mapToResponse(savedPerformance);
    }

    @Override
    public VendorPerformanceResponse updatePerformance(Long performanceId,
                                                       VendorPerformanceRequest request) {

        VendorPerformance performance = vendorPerformanceRepository.findById(performanceId)
                .orElseThrow(() -> new RuntimeException("Vendor Performance not found."));

        BeanUtils.copyProperties(request, performance,
                "performanceId", "createdAt");

        performance.setStatus(
                PerformanceStatus.valueOf(request.getStatus().toUpperCase()));

        VendorPerformance updatedPerformance =
                vendorPerformanceRepository.save(performance);

        return mapToResponse(updatedPerformance);
    }

    @Override
    public VendorPerformanceResponse getPerformanceById(Long performanceId) {

        VendorPerformance performance = vendorPerformanceRepository.findById(performanceId)
                .orElseThrow(() -> new RuntimeException("Vendor Performance not found."));

        return mapToResponse(performance);
    }

    @Override
    public List<VendorPerformanceResponse> getAllPerformance() {

        return vendorPerformanceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VendorPerformanceResponse> getPerformanceByVendor(Long vendorId) {

        return vendorPerformanceRepository.findByVendorId(vendorId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deletePerformance(Long performanceId) {

        VendorPerformance performance = vendorPerformanceRepository.findById(performanceId)
                .orElseThrow(() -> new RuntimeException("Vendor Performance not found."));

        vendorPerformanceRepository.delete(performance);
    }

    /**
     * Convert Entity to Response DTO
     */
    private VendorPerformanceResponse mapToResponse(VendorPerformance performance) {

        VendorPerformanceResponse response = new VendorPerformanceResponse();

        BeanUtils.copyProperties(performance, response);

        response.setStatus(performance.getStatus().name());

        return response;
    }
}