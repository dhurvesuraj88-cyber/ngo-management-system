package com.ngo.accounting.service;

import java.time.LocalDate;
import java.util.List;

import com.ngo.accounting.dto.*;
import com.ngo.accounting.entity.*;

public interface AccountingService {

    // Chart of Accounts
    List<ChartOfAccount> getAllAccounts();
    ChartOfAccount createAccount(ChartOfAccount account);

    // Bank Accounts
    List<BankAccount> getAllBankAccounts();
    BankAccount createBankAccount(BankAccount bankAccount);

    // Income
    List<Income> getAllIncomes();
    Income recordIncome(IncomeRequestDto dto);

    // Expenses
    List<Expense> getAllExpenses();
    Expense recordExpense(ExpenseRequestDto dto);

    // Vouchers
    List<Voucher> getAllVouchers();
    Voucher createVoucher(VoucherRequestDto dto);
    Voucher getVoucherById(Long id);

    // Budget Planning
    List<Budget> getAllBudgets();
    Budget createBudget(BudgetRequestDto dto);

    // Financial Reports
    List<CashBookEntryDto> getCashBook(LocalDate startDate, LocalDate endDate);
    List<LedgerEntryDto> getGeneralLedger(Long accountId, LocalDate startDate, LocalDate endDate);
    TrialBalanceDto getTrialBalance();
    ProfitLossDto getProfitAndLoss(LocalDate startDate, LocalDate endDate);
    BalanceSheetDto getBalanceSheet();
}
