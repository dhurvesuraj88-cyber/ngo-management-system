package com.ngo.management.repository;

import com.ngo.management.model.CsrFundUtilization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CsrFundUtilizationRepository extends JpaRepository<CsrFundUtilization, Long> {
}
