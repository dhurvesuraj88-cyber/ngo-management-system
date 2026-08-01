package com.ngo.inventory.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.inventory.entity.InventoryIssue;
import com.ngo.inventory.enums.IssueStatus;
import com.ngo.inventory.enums.IssueType;

@Repository
public interface InventoryIssueRepository extends JpaRepository<InventoryIssue, Long> {

    boolean existsByIssueNumber(String issueNumber);

    Optional<InventoryIssue> findByIssueNumber(String issueNumber);

    List<InventoryIssue> findByStatus(IssueStatus status);

    List<InventoryIssue> findByIssueType(IssueType issueType);

    List<InventoryIssue> findByIssuedToId(Long issuedToId);

    List<InventoryIssue> findByIssueDate(LocalDate issueDate);

    List<InventoryIssue> findByInventoryInventoryId(Long inventoryId);

}