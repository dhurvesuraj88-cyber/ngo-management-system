package com.ngo.accounting.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.accounting.dto.*;
import com.ngo.accounting.entity.*;
import com.ngo.accounting.service.AccountingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accounting")
@CrossOrigin(origins = "*")
public class AccountingController {

    @Autowired
    private AccountingService accountingService;

    // --- Chart of Accounts ---
    @GetMapping("/accounts")
    public ResponseEntity<List<ChartOfAccount>> getAllAccounts() {
        return ResponseEntity.ok(accountingService.getAllAccounts());
    }

    @PostMapping("/accounts")
    public ResponseEntity<ChartOfAccount> createAccount(@Valid @RequestBody ChartOfAccount account) {
        return new ResponseEntity<>(accountingService.createAccount(account), HttpStatus.CREATED);
    }

    // --- Bank & Cash Accounts ---
    @GetMapping("/bank-accounts")
    public ResponseEntity<List<BankAccount>> getAllBankAccounts() {
        return ResponseEntity.ok(accountingService.getAllBankAccounts());
    }

    @PostMapping("/bank-accounts")
    public ResponseEntity<BankAccount> createBankAccount(@Valid @RequestBody BankAccount bankAccount) {
        return new ResponseEntity<>(accountingService.createBankAccount(bankAccount), HttpStatus.CREATED);
    }

    // --- Income ---
    @GetMapping("/income")
    public ResponseEntity<List<Income>> getAllIncomes() {
        return ResponseEntity.ok(accountingService.getAllIncomes());
    }

    @PostMapping("/income")
    public ResponseEntity<Income> recordIncome(@RequestBody IncomeRequestDto dto) {
        return new ResponseEntity<>(accountingService.recordIncome(dto), HttpStatus.CREATED);
    }

    // --- Expenses ---
    @GetMapping("/expenses")
    public ResponseEntity<List<Expense>> getAllExpenses() {
        return ResponseEntity.ok(accountingService.getAllExpenses());
    }

    @PostMapping("/expenses")
    public ResponseEntity<Expense> recordExpense(@RequestBody ExpenseRequestDto dto) {
        return new ResponseEntity<>(accountingService.recordExpense(dto), HttpStatus.CREATED);
    }

    // --- Vouchers ---
    @GetMapping("/vouchers")
    public ResponseEntity<List<Voucher>> getAllVouchers() {
        return ResponseEntity.ok(accountingService.getAllVouchers());
    }

    @GetMapping("/vouchers/{id}")
    public ResponseEntity<Voucher> getVoucherById(@PathVariable Long id) {
        Voucher voucher = accountingService.getVoucherById(id);
        if (voucher == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(voucher);
    }

    @PostMapping("/vouchers")
    public ResponseEntity<Voucher> createVoucher(@RequestBody VoucherRequestDto dto) {
        return new ResponseEntity<>(accountingService.createVoucher(dto), HttpStatus.CREATED);
    }

    // --- Budget Planning ---
    @GetMapping("/budgets")
    public ResponseEntity<List<Budget>> getAllBudgets() {
        return ResponseEntity.ok(accountingService.getAllBudgets());
    }

    @PostMapping("/budgets")
    public ResponseEntity<Budget> createBudget(@RequestBody BudgetRequestDto dto) {
        return new ResponseEntity<>(accountingService.createBudget(dto), HttpStatus.CREATED);
    }

    // --- Financial Reports ---
    @GetMapping("/reports/cash-book")
    public ResponseEntity<List<CashBookEntryDto>> getCashBook(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(accountingService.getCashBook(startDate, endDate));
    }

    @GetMapping("/reports/general-ledger")
    public ResponseEntity<List<LedgerEntryDto>> getGeneralLedger(
            @RequestParam Long accountId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(accountingService.getGeneralLedger(accountId, startDate, endDate));
    }

    @GetMapping("/reports/trial-balance")
    public ResponseEntity<TrialBalanceDto> getTrialBalance() {
        return ResponseEntity.ok(accountingService.getTrialBalance());
    }

    @GetMapping("/reports/profit-loss")
    public ResponseEntity<ProfitLossDto> getProfitAndLoss(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(accountingService.getProfitAndLoss(startDate, endDate));
    }

    @GetMapping("/reports/balance-sheet")
    public ResponseEntity<BalanceSheetDto> getBalanceSheet() {
        return ResponseEntity.ok(accountingService.getBalanceSheet());
    }
}
