package com.ngo.vendormanagement.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.vendormanagement.entity.PerformanceStatus;
import com.ngo.vendormanagement.entity.VendorPerformance;

public interface VendorPerformanceRepository extends JpaRepository<VendorPerformance, Long> {

    List<VendorPerformance> findByVendorId(Long vendorId);

    List<VendorPerformance> findByStatus(PerformanceStatus status);

    List<VendorPerformance> findByEvaluationDate(LocalDate evaluationDate);

    List<VendorPerformance> findByEvaluatedByContainingIgnoreCase(String evaluatedBy);

    List<VendorPerformance> findByOverallRatingGreaterThanEqual(Double rating);
}