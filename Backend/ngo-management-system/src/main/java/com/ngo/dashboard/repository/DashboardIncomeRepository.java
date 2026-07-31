package com.ngo.dashboard.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.dashboard.entity.IncomeMaster;


@Repository
public interface DashboardIncomeRepository extends JpaRepository<IncomeMaster, Long> {


    List<IncomeMaster> findByProjectId(Long projectId);


    List<IncomeMaster> findByIncomeDate(LocalDate incomeDate);


    List<IncomeMaster> findByIncomeDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );


    List<IncomeMaster> findByIncomeSource(String incomeSource);

}