package com.ngo.volunteer.serviceImpl;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.volunteer.dto.request.VolunteerCertificateRequest;
import com.ngo.volunteer.dto.response.VolunteerCertificateResponse;
import com.ngo.volunteer.entity.VolunteerCertificate;
import com.ngo.volunteer.repository.VolunteerCertificateRepository;
import com.ngo.volunteer.service.VolunteerCertificateService;

@Service
public class VolunteerCertificateServiceImpl
        implements VolunteerCertificateService {

    private final VolunteerCertificateRepository repository;

    public VolunteerCertificateServiceImpl(
            VolunteerCertificateRepository repository) {

        this.repository = repository;
    }

    @Override
    public VolunteerCertificateResponse createCertificate(
            VolunteerCertificateRequest request) {

        VolunteerCertificate certificate =
                new VolunteerCertificate();

        certificate.setVolunteerId(request.getVolunteerId());
        certificate.setCertificateName(request.getCertificateName());
        certificate.setCertificateType(request.getCertificateType());
        certificate.setIssuingOrganization(request.getIssuingOrganization());
        certificate.setIssueDate(request.getIssueDate());
        certificate.setExpiryDate(request.getExpiryDate());
        certificate.setCertificateNumber(request.getCertificateNumber());
        certificate.setCertificateFile(request.getCertificateFile());
        certificate.setRemarks(request.getRemarks());

        VolunteerCertificate saved =
                repository.save(certificate);

        return mapToResponse(saved);
    }

    @Override
    public VolunteerCertificateResponse getCertificateById(
            Long certificateId) {

        VolunteerCertificate certificate =
                repository.findById(certificateId)
                .orElseThrow(() ->
                new RuntimeException(
                "Certificate Not Found"));

        return mapToResponse(certificate);
    }

    @Override
    public List<VolunteerCertificateResponse> getAllCertificates() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VolunteerCertificateResponse> getCertificatesByVolunteerId(
            Long volunteerId) {

        return repository.findByVolunteerId(volunteerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VolunteerCertificateResponse updateCertificate(
            Long certificateId,
            VolunteerCertificateRequest request) {

        VolunteerCertificate certificate =
                repository.findById(certificateId)
                .orElseThrow(() ->
                new RuntimeException(
                "Certificate Not Found"));

        certificate.setVolunteerId(request.getVolunteerId());
        certificate.setCertificateName(request.getCertificateName());
        certificate.setCertificateType(request.getCertificateType());
        certificate.setIssuingOrganization(request.getIssuingOrganization());
        certificate.setIssueDate(request.getIssueDate());
        certificate.setExpiryDate(request.getExpiryDate());
        certificate.setCertificateNumber(request.getCertificateNumber());
        certificate.setCertificateFile(request.getCertificateFile());
        certificate.setRemarks(request.getRemarks());

        VolunteerCertificate updated =
                repository.save(certificate);

        return mapToResponse(updated);
    }

    @Override
    public void deleteCertificate(Long certificateId) {

        repository.deleteById(certificateId);
    }

    private VolunteerCertificateResponse mapToResponse(
            VolunteerCertificate certificate) {

        VolunteerCertificateResponse response =
                new VolunteerCertificateResponse();

        response.setCertificateId(certificate.getCertificateId());
        response.setVolunteerId(certificate.getVolunteerId());
        response.setCertificateName(certificate.getCertificateName());
        response.setCertificateType(certificate.getCertificateType());
        response.setIssuingOrganization(certificate.getIssuingOrganization());
        response.setIssueDate(certificate.getIssueDate());
        response.setExpiryDate(certificate.getExpiryDate());
        response.setCertificateNumber(certificate.getCertificateNumber());
        response.setCertificateFile(certificate.getCertificateFile());
        response.setRemarks(certificate.getRemarks());
        response.setCreatedAt(certificate.getCreatedAt());
        response.setUpdatedAt(certificate.getUpdatedAt());

        return response;
    }
}