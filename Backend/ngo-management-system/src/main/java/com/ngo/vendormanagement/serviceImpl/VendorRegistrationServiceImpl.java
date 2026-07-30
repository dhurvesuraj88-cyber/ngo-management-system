package com.ngo.vendormanagement.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ngo.vendormanagement.dto.request.VendorRegistrationRequest;
import com.ngo.vendormanagement.dto.response.VendorRegistrationResponse;
import com.ngo.vendormanagement.entity.VendorRegistration;
import com.ngo.vendormanagement.repository.VendorRegistrationRepository;
import com.ngo.vendormanagement.service.VendorRegistrationService;

@Service
public class VendorRegistrationServiceImpl implements VendorRegistrationService {

    private final VendorRegistrationRepository vendorRepository;

    public VendorRegistrationServiceImpl(VendorRegistrationRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }

    @Override
    public VendorRegistrationResponse createVendor(VendorRegistrationRequest request) {

        if (vendorRepository.existsByVendorCode(request.getVendorCode())) {
            throw new RuntimeException("Vendor Code already exists.");
        }

        if (vendorRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists.");
        }

        if (vendorRepository.existsByMobileNumber(request.getMobileNumber())) {
            throw new RuntimeException("Mobile Number already exists.");
        }

        VendorRegistration vendor = new VendorRegistration();
        BeanUtils.copyProperties(request, vendor);

        VendorRegistration savedVendor = vendorRepository.save(vendor);

        VendorRegistrationResponse response = new VendorRegistrationResponse();
        BeanUtils.copyProperties(savedVendor, response);

        return response;
    }

    @Override
    public VendorRegistrationResponse updateVendor(Long vendorId, VendorRegistrationRequest request) {

        VendorRegistration vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found."));

        BeanUtils.copyProperties(request, vendor);

        VendorRegistration updatedVendor = vendorRepository.save(vendor);

        VendorRegistrationResponse response = new VendorRegistrationResponse();
        BeanUtils.copyProperties(updatedVendor, response);

        return response;
    }

    @Override
    public VendorRegistrationResponse getVendorById(Long vendorId) {

        VendorRegistration vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found."));

        VendorRegistrationResponse response = new VendorRegistrationResponse();
        BeanUtils.copyProperties(vendor, response);

        return response;
    }

    @Override
    public List<VendorRegistrationResponse> getAllVendors() {

        return vendorRepository.findAll()
                .stream()
                .map(vendor -> {
                    VendorRegistrationResponse response = new VendorRegistrationResponse();
                    BeanUtils.copyProperties(vendor, response);
                    return response;
                })
                .collect(Collectors.toList());
    }

    @Override
    public void deleteVendor(Long vendorId) {

        VendorRegistration vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found."));

        vendorRepository.delete(vendor);
    }
}