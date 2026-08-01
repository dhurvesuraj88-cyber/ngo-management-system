package com.ngo.csr.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.csr.entity.CsrFund;

@Repository
public interface CsrFundRepository extends JpaRepository<CsrFund, Long> {
    List<CsrFund> findByCsrProject_CsrProjectId(Long csrProjectId);
    List<CsrFund> findByCsrPartner_CsrPartnerId(Long csrPartnerId);
}
