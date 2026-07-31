package com.ngo.donation.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donation.entity.DonationCertificate;

@Repository
public interface DonationCertificateRepository extends JpaRepository<DonationCertificate, Long> {

    Optional<DonationCertificate> findByDonationId(Long donationId);

    boolean existsByCertificateNumber(String certificateNumber);

    long countByCertificateNumberStartingWith(String prefix);
}
