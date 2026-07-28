package com.ngo.csr.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.csr.entity.CsrEmployeeVolunteer;

@Repository
public interface CsrEmployeeVolunteerRepository extends JpaRepository<CsrEmployeeVolunteer, Long> {
    List<CsrEmployeeVolunteer> findByCsrPartner_CsrPartnerId(Long csrPartnerId);
    List<CsrEmployeeVolunteer> findByCsrProject_CsrProjectId(Long csrProjectId);
}
