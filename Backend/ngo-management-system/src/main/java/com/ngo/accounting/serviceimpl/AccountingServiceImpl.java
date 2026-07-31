package com.ngo.accounting.serviceimpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.accounting.dto.*;
import com.ngo.accounting.entity.*;
import com.ngo.accounting.enums.*;
import com.ngo.accounting.repository.*;
import com.ngo.accounting.service.AccountingService;

import jakarta.annotation.PostConstruct;

@Service
@Transactional
public class AccountingServiceImpl implements AccountingService {

    @Autowired
    private ChartOfAccountRepository coaRepository;

    @Autowired
    private BankAccountRepository bankAccountRepository;

    @Autowired
    private VoucherRepository voucherRepository;

    @Autowired
    private VoucherItemRepository voucherItemRepository;

    @Autowired
    private IncomeRepository incomeRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private BudgetRepository budgetRepository;

    @PostConstruct
    public void initDefaultAccountingData() {
        if (coaRepository.count() == 0) {
            seedDefaultChartOfAccounts();
        }
        if (bankAccountRepository.count() == 0) {
            seedDefaultBankAccounts();
        }
    }

    private void seedDefaultChartOfAccounts() {
        List<ChartOfAccount> defaultAccounts = List.of(
            ChartOfAccount.builder().accountCode("1010").accountName("Petty Cash Account").accountType(AccountType.ASSET).category(AccountCategory.BANK_AND_CASH).openingBalance(new BigDecimal("15000.00")).currentBalance(new BigDecimal("15000.00")).description("Main office petty cash").isActive(true).build(),
            ChartOfAccount.builder().accountCode("1020").accountName("HDFC Operational Bank Account").accountType(AccountType.ASSET).category(AccountCategory.BANK_AND_CASH).openingBalance(new BigDecimal("250000.00")).currentBalance(new BigDecimal("250000.00")).description("Primary bank account").isActive(true).build(),
            ChartOfAccount.builder().accountCode("1030").accountName("SBI FCRA Account").accountType(AccountType.ASSET).category(AccountCategory.BANK_AND_CASH).openingBalance(new BigDecimal("500000.00")).currentBalance(new BigDecimal("500000.00")).description("Foreign contribution bank account").isActive(true).build(),
            ChartOfAccount.builder().accountCode("1510").accountName("Office Equipment & Computers").accountType(AccountType.ASSET).category(AccountCategory.FIXED_ASSET).openingBalance(new BigDecimal("120000.00")).currentBalance(new BigDecimal("120000.00")).description("Fixed assets equipment").isActive(true).build(),
            
            ChartOfAccount.builder().accountCode("2010").accountName("Accounts Payable & Vendors").accountType(AccountType.LIABILITY).category(AccountCategory.CURRENT_LIABILITY).openingBalance(BigDecimal.ZERO).currentBalance(BigDecimal.ZERO).description("Vendor liabilities").isActive(true).build(),
            ChartOfAccount.builder().accountCode("2020").accountName("Audit & Legal Fees Payable").accountType(AccountType.LIABILITY).category(AccountCategory.CURRENT_LIABILITY).openingBalance(BigDecimal.ZERO).currentBalance(BigDecimal.ZERO).description("Outstanding professional fees").isActive(true).build(),
            
            ChartOfAccount.builder().accountCode("3010").accountName("General Fund / Corpus Fund").accountType(AccountType.EQUITY_NET_ASSETS).category(AccountCategory.UNRESTRICTED_FUNDS).openingBalance(new BigDecimal("885000.00")).currentBalance(new BigDecimal("885000.00")).description("Accumulated net surplus fund").isActive(true).build(),
            
            ChartOfAccount.builder().accountCode("4010").accountName("Public Donations & Contributions").accountType(AccountType.INCOME).category(AccountCategory.DONATION_INCOME).openingBalance(BigDecimal.ZERO).currentBalance(BigDecimal.ZERO).description("Individual donations under 80G").isActive(true).build(),
            ChartOfAccount.builder().accountCode("4020").accountName("Institutional CSR Grants").accountType(AccountType.INCOME).category(AccountCategory.GRANT_INCOME).openingBalance(BigDecimal.ZERO).currentBalance(BigDecimal.ZERO).description("CSR Project grants").isActive(true).build(),
            ChartOfAccount.builder().accountCode("4030").accountName("Government Grants & Subsidies").accountType(AccountType.INCOME).category(AccountCategory.GRANT_INCOME).openingBalance(BigDecimal.ZERO).currentBalance(BigDecimal.ZERO).description("Govt project funding").isActive(true).build(),
            
            ChartOfAccount.builder().accountCode("5010").accountName("Education & Skill Training Expenses").accountType(AccountType.EXPENSE).category(AccountCategory.PROGRAM_EXPENSE).openingBalance(BigDecimal.ZERO).currentBalance(BigDecimal.ZERO).description("Direct education project costs").isActive(true).build(),
            ChartOfAccount.builder().accountCode("5020").accountName("Healthcare & Medical Relief Expenses").accountType(AccountType.EXPENSE).category(AccountCategory.PROGRAM_EXPENSE).openingBalance(BigDecimal.ZERO).currentBalance(BigDecimal.ZERO).description("Medical camps and relief expenses").isActive(true).build(),
            ChartOfAccount.builder().accountCode("5030").accountName("Staff Salaries & Honorarium").accountType(AccountType.EXPENSE).category(AccountCategory.OPERATIONAL_EXPENSE).openingBalance(BigDecimal.ZERO).currentBalance(BigDecimal.ZERO).description("Employee & staff compensation").isActive(true).build(),
            ChartOfAccount.builder().accountCode("5040").accountName("Office Rent & Utilities").accountType(AccountType.EXPENSE).category(AccountCategory.ADMINISTRATIVE_EXPENSE).openingBalance(BigDecimal.ZERO).currentBalance(BigDecimal.ZERO).description("Rent, electricity, water, internet").isActive(true).build()
        );
        coaRepository.saveAll(defaultAccounts);
    }

    private void seedDefaultBankAccounts() {
        ChartOfAccount cashCoa = coaRepository.findByAccountCode("1010").orElse(null);
        ChartOfAccount hdfcCoa = coaRepository.findByAccountCode("1020").orElse(null);
        ChartOfAccount fcraCoa = coaRepository.findByAccountCode("1030").orElse(null);

        List<BankAccount> defaultBankAccounts = List.of(
            BankAccount.builder().accountName("Main Petty Cash Counter").accountNumber("CASH-01").bankName("In-House Cash Desk").branchName("Head Office").accountType(BankAccountType.PETTY_CASH).chartOfAccount(cashCoa).openingBalance(new BigDecimal("15000.00")).currentBalance(new BigDecimal("15000.00")).status("ACTIVE").build(),
            BankAccount.builder().accountName("HDFC Primary Operational Account").accountNumber("5010023948123").bankName("HDFC Bank").branchName("Connaught Place, New Delhi").ifscCode("HDFC0000123").accountType(BankAccountType.CURRENT).chartOfAccount(hdfcCoa).openingBalance(new BigDecimal("250000.00")).currentBalance(new BigDecimal("250000.00")).status("ACTIVE").build(),
            BankAccount.builder().accountName("SBI FCRA Designated Account").accountNumber("40129384756").bankName("State Bank of India").branchName("NDMB Main Branch, New Delhi").ifscCode("SBIN0000691").accountType(BankAccountType.FCRA_ACCOUNT).chartOfAccount(fcraCoa).openingBalance(new BigDecimal("500000.00")).currentBalance(new BigDecimal("500000.00")).status("ACTIVE").build()
        );
        bankAccountRepository.saveAll(defaultBankAccounts);
    }

    @Override
    public List<ChartOfAccount> getAllAccounts() {
        return coaRepository.findAll();
    }

    @Override
    public ChartOfAccount createAccount(ChartOfAccount account) {
        if (account.getOpeningBalance() != null && account.getCurrentBalance() == null) {
            account.setCurrentBalance(account.getOpeningBalance());
        }
        return coaRepository.save(account);
    }

    @Override
    public List<BankAccount> getAllBankAccounts() {
        return bankAccountRepository.findAll();
    }

    @Override
    public BankAccount createBankAccount(BankAccount bankAccount) {
        if (bankAccount.getOpeningBalance() != null && bankAccount.getCurrentBalance() == null) {
            bankAccount.setCurrentBalance(bankAccount.getOpeningBalance());
        }
        return bankAccountRepository.save(bankAccount);
    }

    @Override
    public List<Income> getAllIncomes() {
        return incomeRepository.findAll();
    }

    @Override
    public Income recordIncome(IncomeRequestDto dto) {
        ChartOfAccount coa = coaRepository.findById(dto.getChartOfAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid Chart of Account ID: " + dto.getChartOfAccountId()));
        BankAccount bankAcc = bankAccountRepository.findById(dto.getBankAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid Bank Account ID: " + dto.getBankAccountId()));

        String incNumber = "INC-" + System.currentTimeMillis() % 1000000;

        // Create Double-Entry Voucher
        Voucher voucher = Voucher.builder()
                .voucherNumber("RV-" + System.currentTimeMillis() % 1000000)
                .voucherType(VoucherType.RECEIPT)
                .voucherDate(dto.getIncomeDate() != null ? dto.getIncomeDate() : LocalDate.now())
                .referenceNo(dto.getReferenceNumber())
                .narration("Income receipt from " + dto.getSourceName() + " (" + dto.getIncomeType() + ")")
                .totalAmount(dto.getAmount())
                .status(VoucherStatus.POSTED)
                .createdBy("System Accountant")
                .build();

        VoucherItem debitBankItem = VoucherItem.builder()
                .voucher(voucher)
                .chartOfAccount(bankAcc.getChartOfAccount())
                .accountName(bankAcc.getAccountName())
                .entryType(EntryType.DEBIT)
                .amount(dto.getAmount())
                .particulars("Debit to " + bankAcc.getAccountName())
                .build();

        VoucherItem creditIncomeItem = VoucherItem.builder()
                .voucher(voucher)
                .chartOfAccount(coa)
                .accountName(coa.getAccountName())
                .entryType(EntryType.CREDIT)
                .amount(dto.getAmount())
                .particulars("Credit to Income: " + coa.getAccountName())
                .build();

        voucher.getItems().add(debitBankItem);
        voucher.getItems().add(creditIncomeItem);

        Voucher savedVoucher = voucherRepository.save(voucher);

        // Update Bank Balance & Chart of Account Balance
        bankAcc.setCurrentBalance(bankAcc.getCurrentBalance().add(dto.getAmount()));
        bankAccountRepository.save(bankAcc);

        if (bankAcc.getChartOfAccount() != null) {
            ChartOfAccount bankCoa = bankAcc.getChartOfAccount();
            bankCoa.setCurrentBalance(bankCoa.getCurrentBalance().add(dto.getAmount()));
            coaRepository.save(bankCoa);
        }

        coa.setCurrentBalance(coa.getCurrentBalance().add(dto.getAmount()));
        coaRepository.save(coa);

        Income income = Income.builder()
                .incomeNumber(incNumber)
                .sourceName(dto.getSourceName())
                .incomeType(dto.getIncomeType())
                .chartOfAccount(coa)
                .bankAccount(bankAcc)
                .amount(dto.getAmount())
                .incomeDate(dto.getIncomeDate() != null ? dto.getIncomeDate() : LocalDate.now())
                .paymentMode(dto.getPaymentMode())
                .referenceNumber(dto.getReferenceNumber())
                .donorPanTaxId(dto.getDonorPanTaxId())
                .remarks(dto.getRemarks())
                .status(IncomeStatus.RECEIVED)
                .voucher(savedVoucher)
                .build();

        return incomeRepository.save(income);
    }

    @Override
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    @Override
    public Expense recordExpense(ExpenseRequestDto dto) {
        ChartOfAccount coa = coaRepository.findById(dto.getChartOfAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid Chart of Account ID: " + dto.getChartOfAccountId()));
        BankAccount bankAcc = bankAccountRepository.findById(dto.getBankAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid Bank Account ID: " + dto.getBankAccountId()));

        String expNumber = "EXP-" + System.currentTimeMillis() % 1000000;

        // Create Double-Entry Voucher
        Voucher voucher = Voucher.builder()
                .voucherNumber("PV-" + System.currentTimeMillis() % 1000000)
                .voucherType(VoucherType.PAYMENT)
                .voucherDate(dto.getExpenseDate() != null ? dto.getExpenseDate() : LocalDate.now())
                .referenceNo(dto.getReferenceNumber())
                .narration("Expense payment to " + dto.getPayeeVendorName() + " (" + dto.getCategory() + ")")
                .totalAmount(dto.getAmount())
                .status(VoucherStatus.POSTED)
                .createdBy("System Accountant")
                .build();

        VoucherItem debitExpenseItem = VoucherItem.builder()
                .voucher(voucher)
                .chartOfAccount(coa)
                .accountName(coa.getAccountName())
                .entryType(EntryType.DEBIT)
                .amount(dto.getAmount())
                .particulars("Debit Expense: " + coa.getAccountName())
                .build();

        VoucherItem creditBankItem = VoucherItem.builder()
                .voucher(voucher)
                .chartOfAccount(bankAcc.getChartOfAccount())
                .accountName(bankAcc.getAccountName())
                .entryType(EntryType.CREDIT)
                .amount(dto.getAmount())
                .particulars("Credit Bank: " + bankAcc.getAccountName())
                .build();

        voucher.getItems().add(debitExpenseItem);
        voucher.getItems().add(creditBankItem);

        Voucher savedVoucher = voucherRepository.save(voucher);

        // Update Bank Balance & Chart of Account Balance
        bankAcc.setCurrentBalance(bankAcc.getCurrentBalance().subtract(dto.getAmount()));
        bankAccountRepository.save(bankAcc);

        if (bankAcc.getChartOfAccount() != null) {
            ChartOfAccount bankCoa = bankAcc.getChartOfAccount();
            bankCoa.setCurrentBalance(bankCoa.getCurrentBalance().subtract(dto.getAmount()));
            coaRepository.save(bankCoa);
        }

        coa.setCurrentBalance(coa.getCurrentBalance().add(dto.getAmount()));
        coaRepository.save(coa);

        // Update budget utilization if budget exists for this Chart of Account
        List<Budget> budgets = budgetRepository.findAll();
        for (Budget b : budgets) {
            if (b.getChartOfAccount() != null && b.getChartOfAccount().getAccountId().equals(coa.getAccountId())) {
                b.setUtilizedAmount(b.getUtilizedAmount().add(dto.getAmount()));
                b.setRemainingAmount(b.getAllocatedAmount().subtract(b.getUtilizedAmount()));
                if (b.getUtilizedAmount().compareTo(b.getAllocatedAmount()) > 0) {
                    b.setStatus(BudgetStatus.OVER_BUDGET);
                }
                budgetRepository.save(b);
            }
        }

        Expense expense = Expense.builder()
                .expenseNumber(expNumber)
                .payeeVendorName(dto.getPayeeVendorName())
                .category(dto.getCategory())
                .chartOfAccount(coa)
                .bankAccount(bankAcc)
                .amount(dto.getAmount())
                .expenseDate(dto.getExpenseDate() != null ? dto.getExpenseDate() : LocalDate.now())
                .paymentMode(dto.getPaymentMode())
                .referenceNumber(dto.getReferenceNumber())
                .billReceiptNo(dto.getBillReceiptNo())
                .remarks(dto.getRemarks())
                .status(ExpenseStatus.PAID)
                .voucher(savedVoucher)
                .build();

        return expenseRepository.save(expense);
    }

    @Override
    public List<Voucher> getAllVouchers() {
        return voucherRepository.findAll();
    }

    @Override
    public Voucher createVoucher(VoucherRequestDto dto) {
        BigDecimal totalDebit = BigDecimal.ZERO;
        BigDecimal totalCredit = BigDecimal.ZERO;

        for (VoucherItemDto itemDto : dto.getItems()) {
            if (itemDto.getEntryType() == EntryType.DEBIT) {
                totalDebit = totalDebit.add(itemDto.getAmount());
            } else {
                totalCredit = totalCredit.add(itemDto.getAmount());
            }
        }

        if (totalDebit.compareTo(totalCredit) != 0) {
            throw new IllegalArgumentException("Unbalanced Voucher! Total Debit (" + totalDebit + ") must equal Total Credit (" + totalCredit + ").");
        }

        Voucher voucher = Voucher.builder()
                .voucherNumber(dto.getVoucherNumber() != null ? dto.getVoucherNumber() : "VOU-" + System.currentTimeMillis() % 1000000)
                .voucherType(dto.getVoucherType() != null ? dto.getVoucherType() : VoucherType.JOURNAL)
                .voucherDate(dto.getVoucherDate() != null ? dto.getVoucherDate() : LocalDate.now())
                .referenceNo(dto.getReferenceNo())
                .narration(dto.getNarration())
                .totalAmount(totalDebit)
                .status(VoucherStatus.POSTED)
                .createdBy(dto.getCreatedBy() != null ? dto.getCreatedBy() : "Admin Accountant")
                .build();

        for (VoucherItemDto itemDto : dto.getItems()) {
            ChartOfAccount coa = coaRepository.findById(itemDto.getAccountId())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid Chart of Account ID: " + itemDto.getAccountId()));

            VoucherItem item = VoucherItem.builder()
                    .voucher(voucher)
                    .chartOfAccount(coa)
                    .accountName(coa.getAccountName())
                    .entryType(itemDto.getEntryType())
                    .amount(itemDto.getAmount())
                    .particulars(itemDto.getParticulars())
                    .build();

            voucher.getItems().add(item);

            // Update account balance based on normal balances
            if (itemDto.getEntryType() == EntryType.DEBIT) {
                if (coa.getAccountType() == AccountType.ASSET || coa.getAccountType() == AccountType.EXPENSE) {
                    coa.setCurrentBalance(coa.getCurrentBalance().add(itemDto.getAmount()));
                } else {
                    coa.setCurrentBalance(coa.getCurrentBalance().subtract(itemDto.getAmount()));
                }
            } else {
                if (coa.getAccountType() == AccountType.LIABILITY || coa.getAccountType() == AccountType.EQUITY_NET_ASSETS || coa.getAccountType() == AccountType.INCOME) {
                    coa.setCurrentBalance(coa.getCurrentBalance().add(itemDto.getAmount()));
                } else {
                    coa.setCurrentBalance(coa.getCurrentBalance().subtract(itemDto.getAmount()));
                }
            }
            coaRepository.save(coa);
        }

        return voucherRepository.save(voucher);
    }

    @Override
    public Voucher getVoucherById(Long id) {
        return voucherRepository.findById(id).orElse(null);
    }

    @Override
    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }

    @Override
    public Budget createBudget(BudgetRequestDto dto) {
        ChartOfAccount coa = null;
        if (dto.getChartOfAccountId() != null) {
            coa = coaRepository.findById(dto.getChartOfAccountId()).orElse(null);
        }

        BigDecimal remaining = dto.getAllocatedAmount();

        Budget budget = Budget.builder()
                .fiscalYear(dto.getFiscalYear())
                .budgetTitle(dto.getBudgetTitle())
                .projectName(dto.getProjectName())
                .chartOfAccount(coa)
                .allocatedAmount(dto.getAllocatedAmount())
                .utilizedAmount(BigDecimal.ZERO)
                .remainingAmount(remaining)
                .startDate(dto.getStartDate() != null ? dto.getStartDate() : LocalDate.now())
                .endDate(dto.getEndDate() != null ? dto.getEndDate() : LocalDate.now().plusYears(1))
                .status(BudgetStatus.APPROVED)
                .build();

        return budgetRepository.save(budget);
    }

    @Override
    public List<CashBookEntryDto> getCashBook(LocalDate startDate, LocalDate endDate) {
        if (startDate == null) startDate = LocalDate.now().minusMonths(6);
        if (endDate == null) endDate = LocalDate.now().plusDays(1);

        List<Voucher> vouchers = voucherRepository.findVouchersInDateRange(startDate, endDate);
        List<CashBookEntryDto> cashBookEntries = new ArrayList<>();
        BigDecimal runningBalance = new BigDecimal("265000.00"); // Base initial cash/bank balance

        for (Voucher v : vouchers) {
            BigDecimal debit = BigDecimal.ZERO;
            BigDecimal credit = BigDecimal.ZERO;
            String bankAccountName = "Cash / Bank";

            for (VoucherItem item : v.getItems()) {
                if (item.getChartOfAccount() != null && item.getChartOfAccount().getCategory() == AccountCategory.BANK_AND_CASH) {
                    bankAccountName = item.getChartOfAccount().getAccountName();
                    if (item.getEntryType() == EntryType.DEBIT) {
                        debit = debit.add(item.getAmount());
                    } else {
                        credit = credit.add(item.getAmount());
                    }
                }
            }

            if (debit.compareTo(BigDecimal.ZERO) > 0 || credit.compareTo(BigDecimal.ZERO) > 0) {
                runningBalance = runningBalance.add(debit).subtract(credit);

                CashBookEntryDto entry = CashBookEntryDto.builder()
                        .date(v.getVoucherDate())
                        .voucherNumber(v.getVoucherNumber())
                        .voucherType(v.getVoucherType().name())
                        .particular(v.getNarration())
                        .bankAccountName(bankAccountName)
                        .debitAmount(debit)
                        .creditAmount(credit)
                        .runningBalance(runningBalance)
                        .build();

                cashBookEntries.add(entry);
            }
        }
        return cashBookEntries;
    }

    @Override
    public List<LedgerEntryDto> getGeneralLedger(Long accountId, LocalDate startDate, LocalDate endDate) {
        if (startDate == null) startDate = LocalDate.now().minusMonths(12);
        if (endDate == null) endDate = LocalDate.now().plusDays(1);

        ChartOfAccount coa = coaRepository.findById(accountId).orElse(null);
        BigDecimal runningBalance = (coa != null && coa.getOpeningBalance() != null) ? coa.getOpeningBalance() : BigDecimal.ZERO;

        List<VoucherItem> items = voucherItemRepository.findLedgerItemsForAccount(accountId, startDate, endDate);
        List<LedgerEntryDto> ledgerEntries = new ArrayList<>();

        for (VoucherItem item : items) {
            BigDecimal debit = item.getEntryType() == EntryType.DEBIT ? item.getAmount() : BigDecimal.ZERO;
            BigDecimal credit = item.getEntryType() == EntryType.CREDIT ? item.getAmount() : BigDecimal.ZERO;

            if (coa != null && (coa.getAccountType() == AccountType.ASSET || coa.getAccountType() == AccountType.EXPENSE)) {
                runningBalance = runningBalance.add(debit).subtract(credit);
            } else {
                runningBalance = runningBalance.add(credit).subtract(debit);
            }

            LedgerEntryDto entry = LedgerEntryDto.builder()
                    .date(item.getVoucher().getVoucherDate())
                    .voucherNumber(item.getVoucher().getVoucherNumber())
                    .voucherType(item.getVoucher().getVoucherType().name())
                    .narration(item.getParticulars() != null ? item.getParticulars() : item.getVoucher().getNarration())
                    .debitAmount(debit)
                    .creditAmount(credit)
                    .runningBalance(runningBalance)
                    .build();

            ledgerEntries.add(entry);
        }

        return ledgerEntries;
    }

    @Override
    public TrialBalanceDto getTrialBalance() {
        List<ChartOfAccount> accounts = coaRepository.findAll();
        List<TrialBalanceDto.TrialBalanceRow> rows = new ArrayList<>();
        BigDecimal totalDebit = BigDecimal.ZERO;
        BigDecimal totalCredit = BigDecimal.ZERO;

        for (ChartOfAccount acc : accounts) {
            BigDecimal debit = BigDecimal.ZERO;
            BigDecimal credit = BigDecimal.ZERO;

            if (acc.getAccountType() == AccountType.ASSET || acc.getAccountType() == AccountType.EXPENSE) {
                debit = acc.getCurrentBalance();
            } else {
                credit = acc.getCurrentBalance();
            }

            totalDebit = totalDebit.add(debit);
            totalCredit = totalCredit.add(credit);

            rows.add(TrialBalanceDto.TrialBalanceRow.builder()
                    .accountCode(acc.getAccountCode())
                    .accountName(acc.getAccountName())
                    .accountType(acc.getAccountType().name())
                    .debitBalance(debit)
                    .creditBalance(credit)
                    .build());
        }

        return TrialBalanceDto.builder()
                .rows(rows)
                .totalDebit(totalDebit)
                .totalCredit(totalCredit)
                .isBalanced(totalDebit.compareTo(totalCredit) == 0)
                .build();
    }

    @Override
    public ProfitLossDto getProfitAndLoss(LocalDate startDate, LocalDate endDate) {
        List<ChartOfAccount> incomeAccounts = coaRepository.findByAccountType(AccountType.INCOME);
        List<ChartOfAccount> expenseAccounts = coaRepository.findByAccountType(AccountType.EXPENSE);

        List<ProfitLossDto.StatementRow> incomeRows = new ArrayList<>();
        List<ProfitLossDto.StatementRow> expenseRows = new ArrayList<>();

        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpenses = BigDecimal.ZERO;

        for (ChartOfAccount acc : incomeAccounts) {
            incomeRows.add(ProfitLossDto.StatementRow.builder()
                    .category(acc.getCategory().name())
                    .accountName(acc.getAccountName())
                    .amount(acc.getCurrentBalance())
                    .build());
            totalIncome = totalIncome.add(acc.getCurrentBalance());
        }

        for (ChartOfAccount acc : expenseAccounts) {
            expenseRows.add(ProfitLossDto.StatementRow.builder()
                    .category(acc.getCategory().name())
                    .accountName(acc.getAccountName())
                    .amount(acc.getCurrentBalance())
                    .build());
            totalExpenses = totalExpenses.add(acc.getCurrentBalance());
        }

        BigDecimal netSurplusOrDeficit = totalIncome.subtract(totalExpenses);

        return ProfitLossDto.builder()
                .incomeRows(incomeRows)
                .expenseRows(expenseRows)
                .totalIncome(totalIncome)
                .totalExpenses(totalExpenses)
                .netSurplusOrDeficit(netSurplusOrDeficit)
                .build();
    }

    @Override
    public BalanceSheetDto getBalanceSheet() {
        List<ChartOfAccount> assetAccounts = coaRepository.findByAccountType(AccountType.ASSET);
        List<ChartOfAccount> liabilityAccounts = coaRepository.findByAccountType(AccountType.LIABILITY);
        List<ChartOfAccount> equityAccounts = coaRepository.findByAccountType(AccountType.EQUITY_NET_ASSETS);

        List<BalanceSheetDto.BalanceSheetRow> assetRows = new ArrayList<>();
        List<BalanceSheetDto.BalanceSheetRow> liabilityRows = new ArrayList<>();
        List<BalanceSheetDto.BalanceSheetRow> equityRows = new ArrayList<>();

        BigDecimal totalAssets = BigDecimal.ZERO;
        BigDecimal totalLiabilities = BigDecimal.ZERO;
        BigDecimal totalEquity = BigDecimal.ZERO;

        for (ChartOfAccount acc : assetAccounts) {
            assetRows.add(BalanceSheetDto.BalanceSheetRow.builder()
                    .category(acc.getCategory().name())
                    .accountName(acc.getAccountName())
                    .amount(acc.getCurrentBalance())
                    .build());
            totalAssets = totalAssets.add(acc.getCurrentBalance());
        }

        for (ChartOfAccount acc : liabilityAccounts) {
            liabilityRows.add(BalanceSheetDto.BalanceSheetRow.builder()
                    .category(acc.getCategory().name())
                    .accountName(acc.getAccountName())
                    .amount(acc.getCurrentBalance())
                    .build());
            totalLiabilities = totalLiabilities.add(acc.getCurrentBalance());
        }

        // Include Profit & Loss surplus in Equity/Net Assets
        ProfitLossDto pnl = getProfitAndLoss(null, null);
        BigDecimal netSurplus = pnl.getNetSurplusOrDeficit();

        for (ChartOfAccount acc : equityAccounts) {
            BigDecimal amt = acc.getCurrentBalance();
            equityRows.add(BalanceSheetDto.BalanceSheetRow.builder()
                    .category(acc.getCategory().name())
                    .accountName(acc.getAccountName())
                    .amount(amt)
                    .build());
            totalEquity = totalEquity.add(amt);
        }

        if (netSurplus != null && netSurplus.compareTo(BigDecimal.ZERO) != 0) {
            equityRows.add(BalanceSheetDto.BalanceSheetRow.builder()
                    .category("ACCUMULATED_SURPLUS")
                    .accountName("Current Period Net Surplus / Deficit")
                    .amount(netSurplus)
                    .build());
            totalEquity = totalEquity.add(netSurplus);
        }

        BigDecimal totalLiabEquity = totalLiabilities.add(totalEquity);

        return BalanceSheetDto.builder()
                .assetRows(assetRows)
                .liabilityRows(liabilityRows)
                .equityRows(equityRows)
                .totalAssets(totalAssets)
                .totalLiabilities(totalLiabilities)
                .totalEquityNetAssets(totalEquity)
                .totalLiabilitiesAndEquity(totalLiabEquity)
                .isBalanced(totalAssets.compareTo(totalLiabEquity) == 0)
                .build();
    }
}
