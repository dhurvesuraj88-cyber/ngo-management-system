package com.ngo.csr.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.csr.entity.CsrPartnerMaster;
import com.ngo.csr.enums.PartnerStatus;

@Repository
public interface CsrPartnerMasterRepository extends JpaRepository<CsrPartnerMaster, Long> {
    List<CsrPartnerMaster> findByStatus(PartnerStatus status);
}
