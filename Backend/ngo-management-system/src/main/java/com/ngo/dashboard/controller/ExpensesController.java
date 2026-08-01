package com.ngo.dashboard.controller;


import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.ngo.dashboard.entity.ExpenseMaster;
import com.ngo.dashboard.service.ExpensesService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/dash/expenses")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ExpensesController {


    private final ExpensesService expenseService;



    @PostMapping
    public ResponseEntity<ExpenseMaster> createExpense(
            @RequestBody ExpenseMaster expense) {


        return new ResponseEntity<>(
                expenseService.createExpense(expense),
                HttpStatus.CREATED
        );
    }




    @GetMapping
    public ResponseEntity<List<ExpenseMaster>> getAllExpenses(){

        return ResponseEntity.ok(
                expenseService.getAllExpenses()
        );
    }





    @GetMapping("/{id}")
    public ResponseEntity<ExpenseMaster> getExpenseById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                expenseService.getExpenseById(id)
        );
    }





    @PutMapping("/{id}")
    public ResponseEntity<ExpenseMaster> updateExpense(
            @PathVariable Long id,
            @RequestBody ExpenseMaster expense){


        return ResponseEntity.ok(
                expenseService.updateExpense(id, expense)
        );
    }





    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(
            @PathVariable Long id){

        expenseService.deleteExpense(id);

        return ResponseEntity.ok(
                "Expense deleted successfully"
        );
    }





    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<ExpenseMaster>> getByProject(
            @PathVariable Long projectId){


        return ResponseEntity.ok(
                expenseService.getExpensesByProject(projectId)
        );
    }





    @GetMapping("/vendor/{vendorId}")
    public ResponseEntity<List<ExpenseMaster>> getByVendor(
            @PathVariable Long vendorId){


        return ResponseEntity.ok(
                expenseService.getExpensesByVendor(vendorId)
        );
    }





    @GetMapping("/date-range")
    public ResponseEntity<List<ExpenseMaster>> getByDateRange(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,


            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate

    ){

        return ResponseEntity.ok(
                expenseService.getExpensesByDateRange(
                        startDate,
                        endDate
                )
        );
    }

}