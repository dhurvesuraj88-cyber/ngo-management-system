package com.ngo.profile.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.profile.entity.NgoBankAccount;

@Repository
public interface NgoBankAccountRepository
        extends JpaRepository<NgoBankAccount, Long> {

    List<NgoBankAccount> findByNgoId(Long ngoId);

    Optional<NgoBankAccount> findByNgoIdAndId(Long ngoId, Long accountId);

    Optional<NgoBankAccount> findByNgoIdAndPrimaryAccountTrue(Long ngoId);

    boolean existsByAccountNumber(String accountNumber);

    List<NgoBankAccount> findByNgoIdAndDeletedFalse(Long ngoId);

    Optional<NgoBankAccount> findByNgoIdAndIdAndDeletedFalse(Long ngoId,
                                                             Long accountId);

    Optional<NgoBankAccount> findByNgoIdAndPrimaryAccountTrueAndDeletedFalse(Long ngoId);
}