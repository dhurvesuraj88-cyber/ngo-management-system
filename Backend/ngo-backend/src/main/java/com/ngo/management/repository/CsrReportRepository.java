package com.ngo.management.repository;

import com.ngo.management.model.CsrReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CsrReportRepository extends JpaRepository<CsrReport, Long> {
}
