package com.ngo.profile.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.profile.entity.NgoTaxDetails;

@Repository
public interface NgoTaxDetailsRepository extends JpaRepository<NgoTaxDetails, Long> {

    Optional<NgoTaxDetails> findByNgoId(Long ngoId);

    boolean existsByPanNumber(String panNumber);

    boolean existsByGstNumber(String gstNumber);
}