package com.ngo.volunteer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.volunteer.entity.VolunteerCertificate;

@Repository
public interface VolunteerCertificateRepository
        extends JpaRepository<VolunteerCertificate, Long> {

    // Get all certificates of a volunteer
    List<VolunteerCertificate> findByVolunteerId(Long volunteerId);

    // Get certificates by type
    List<VolunteerCertificate> findByCertificateType(String certificateType);

    // Search by certificate number
    VolunteerCertificate findByCertificateNumber(String certificateNumber);

}