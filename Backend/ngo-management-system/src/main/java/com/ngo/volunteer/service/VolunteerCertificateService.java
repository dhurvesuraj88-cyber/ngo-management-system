package com.ngo.volunteer.service;

import java.util.List;

import com.ngo.volunteer.dto.request.VolunteerCertificateRequest;
import com.ngo.volunteer.dto.response.VolunteerCertificateResponse;





public interface VolunteerCertificateService {

    // Create
    VolunteerCertificateResponse createCertificate(
            VolunteerCertificateRequest request);

    // Get By Id
    VolunteerCertificateResponse getCertificateById(
            Long certificateId);

    // Get All
    List<VolunteerCertificateResponse> getAllCertificates();

    // Get By Volunteer
    List<VolunteerCertificateResponse> getCertificatesByVolunteerId(
            Long volunteerId);

    // Update
    VolunteerCertificateResponse updateCertificate(
            Long certificateId,
            VolunteerCertificateRequest request);

    // Delete
    void deleteCertificate(Long certificateId);

}