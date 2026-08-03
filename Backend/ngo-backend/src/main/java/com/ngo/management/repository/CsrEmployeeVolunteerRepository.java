package com.ngo.management.repository;

import com.ngo.management.model.CsrEmployeeVolunteer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CsrEmployeeVolunteerRepository extends JpaRepository<CsrEmployeeVolunteer, Long> {
}
