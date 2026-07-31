package com.ngo.accounting.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.accounting.entity.BankAccount;
import com.ngo.accounting.enums.BankAccountType;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    List<BankAccount> findByAccountType(BankAccountType accountType);
    List<BankAccount> findByStatus(String status);
}
