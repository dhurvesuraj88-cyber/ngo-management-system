package com.ngo.accounting.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.accounting.entity.ChartOfAccount;
import com.ngo.accounting.enums.AccountCategory;
import com.ngo.accounting.enums.AccountType;

@Repository
public interface ChartOfAccountRepository extends JpaRepository<ChartOfAccount, Long> {
    Optional<ChartOfAccount> findByAccountCode(String accountCode);
    List<ChartOfAccount> findByAccountType(AccountType accountType);
    List<ChartOfAccount> findByCategory(AccountCategory category);
    List<ChartOfAccount> findByIsActiveTrue();
}
