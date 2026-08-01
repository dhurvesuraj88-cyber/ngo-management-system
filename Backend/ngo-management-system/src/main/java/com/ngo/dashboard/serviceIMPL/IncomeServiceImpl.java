package com.ngo.dashboard.serviceIMPL;


import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.dashboard.entity.IncomeMaster;
import com.ngo.dashboard.repository.DashboardIncomeRepository;
import com.ngo.dashboard.service.IncomeService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class IncomeServiceImpl implements IncomeService {


    private final DashboardIncomeRepository incomeRepository;



    @Override
    public IncomeMaster createIncome(IncomeMaster income) {

        return incomeRepository.save(income);
    }



    @Override
    public List<IncomeMaster> getAllIncome() {

        return incomeRepository.findAll();
    }



    @Override
    public IncomeMaster getIncomeById(Long id) {

        return incomeRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Income not found with id : " + id
                    )
                );
    }




    @Override
    public IncomeMaster updateIncome(
            Long id,
            IncomeMaster income) {


        IncomeMaster existing = getIncomeById(id);


        existing.setIncomeSource(
                income.getIncomeSource()
        );

        existing.setAmount(
                income.getAmount()
        );

        existing.setIncomeDate(
                income.getIncomeDate()
        );

        existing.setProjectId(
                income.getProjectId()
        );

        existing.setRemarks(
                income.getRemarks()
        );


        return incomeRepository.save(existing);
    }




    @Override
    public void deleteIncome(Long id) {


        IncomeMaster income = getIncomeById(id);

        incomeRepository.delete(income);
    }





    @Override
    public List<IncomeMaster> getIncomeByProject(
            Long projectId) {


        return incomeRepository.findByProjectId(projectId);
    }





    @Override
    public List<IncomeMaster> getIncomeByDateRange(
            LocalDate startDate,
            LocalDate endDate) {


        return incomeRepository.findByIncomeDateBetween(
                startDate,
                endDate
        );
    }

}