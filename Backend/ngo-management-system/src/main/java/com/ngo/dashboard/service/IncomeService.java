package com.ngo.dashboard.service;

import java.time.LocalDate;
import java.util.List;

import com.ngo.dashboard.entity.IncomeMaster;


public interface IncomeService {


    IncomeMaster createIncome(IncomeMaster income);


    List<IncomeMaster> getAllIncome();


    IncomeMaster getIncomeById(Long id);


    IncomeMaster updateIncome(Long id, IncomeMaster income);


    void deleteIncome(Long id);


    List<IncomeMaster> getIncomeByProject(Long projectId);


    List<IncomeMaster> getIncomeByDateRange(
            LocalDate startDate,
            LocalDate endDate
    );

}