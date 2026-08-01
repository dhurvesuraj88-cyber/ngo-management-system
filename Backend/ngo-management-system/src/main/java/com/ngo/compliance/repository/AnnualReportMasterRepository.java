package com.ngo.compliance.repository;

import com.ngo.compliance.entity.AnnualReportMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnnualReportMasterRepository extends JpaRepository<AnnualReportMaster, Long> {
    List<AnnualReportMaster> findByFinancialYear(String financialYear);
}
