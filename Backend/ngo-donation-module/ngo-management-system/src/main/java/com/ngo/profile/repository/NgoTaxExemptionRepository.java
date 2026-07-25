package com.ngo.profile.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.profile.entity.NgoTaxExemption;

@Repository
public interface NgoTaxExemptionRepository extends JpaRepository<NgoTaxExemption, Long> {

    Optional<NgoTaxExemption> findByNgoId(Long ngoId);

    boolean existsByRegistration12A(String registration12A);

    boolean existsByRegistration80G(String registration80G);
}