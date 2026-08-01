package com.ngo.dashboard.controller;


import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.ngo.dashboard.entity.IncomeMaster;
import com.ngo.dashboard.service.IncomeService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/dash/incomes")
@RequiredArgsConstructor
@CrossOrigin("*")
public class IncomeController {



    private final IncomeService incomeService;




    @PostMapping
    public ResponseEntity<IncomeMaster> createIncome(
            @RequestBody IncomeMaster income) {


        return new ResponseEntity<>(
                incomeService.createIncome(income),
                HttpStatus.CREATED
        );
    }





    @GetMapping
    public ResponseEntity<List<IncomeMaster>> getAllIncome(){


        return ResponseEntity.ok(
                incomeService.getAllIncome()
        );
    }





    @GetMapping("/{id}")
    public ResponseEntity<IncomeMaster> getIncomeById(
            @PathVariable Long id){


        return ResponseEntity.ok(
                incomeService.getIncomeById(id)
        );
    }





    @PutMapping("/{id}")
    public ResponseEntity<IncomeMaster> updateIncome(
            @PathVariable Long id,
            @RequestBody IncomeMaster income){


        return ResponseEntity.ok(
                incomeService.updateIncome(id, income)
        );
    }





    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIncome(
            @PathVariable Long id){


        incomeService.deleteIncome(id);


        return ResponseEntity.ok(
                "Income deleted successfully"
        );
    }





    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<IncomeMaster>> getByProject(
            @PathVariable Long projectId){


        return ResponseEntity.ok(
                incomeService.getIncomeByProject(projectId)
        );
    }





    @GetMapping("/date-range")
    public ResponseEntity<List<IncomeMaster>> getByDateRange(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,


            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate

    ){

        return ResponseEntity.ok(
                incomeService.getIncomeByDateRange(
                        startDate,
                        endDate
                )
        );
    }

}