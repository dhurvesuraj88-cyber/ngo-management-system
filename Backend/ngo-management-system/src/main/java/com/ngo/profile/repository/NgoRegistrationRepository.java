package com.ngo.profile.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.profile.entity.NgoRegistration;

@Repository
public interface NgoRegistrationRepository extends JpaRepository<NgoRegistration, Long> {

    Optional<NgoRegistration> findByNgoId(Long ngoId);

    boolean existsByRegistrationNumber(String registrationNumber);
}