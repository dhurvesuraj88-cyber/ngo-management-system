package com.ngo.csr.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.csr.entity.CsrFundUtilization;

@Repository
public interface CsrFundUtilizationRepository extends JpaRepository<CsrFundUtilization, Long> {
    List<CsrFundUtilization> findByCsrProject_CsrProjectId(Long csrProjectId);
}
