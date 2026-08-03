package com.ngo.management.repository;

import com.ngo.management.model.CsrProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CsrProjectRepository extends JpaRepository<CsrProject, Long> {
}
