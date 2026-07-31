package com.ngo.csr.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.csr.controller.CsrReport;

@Repository
public interface CsrReportRepository extends JpaRepository<CsrReport, Long> {
    List<CsrReport> findByCsrProject_CsrProjectId(Long csrProjectId);
}
