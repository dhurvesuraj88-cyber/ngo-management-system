package com.ngo.management.repository;

import com.ngo.management.model.ComplianceDoc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplianceDocRepository extends JpaRepository<ComplianceDoc, Long> {}
