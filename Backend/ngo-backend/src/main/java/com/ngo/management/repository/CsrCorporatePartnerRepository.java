package com.ngo.management.repository;

import com.ngo.management.model.CsrCorporatePartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CsrCorporatePartnerRepository extends JpaRepository<CsrCorporatePartner, Long> {
}
