package com.ngo.inventory.service;

import java.time.LocalDate;
import java.util.List;

import com.ngo.inventory.entity.InventoryIssue;
import com.ngo.inventory.enums.IssueStatus;
import com.ngo.inventory.enums.IssueType;

public interface InventoryIssueService {

    InventoryIssue createIssue(InventoryIssue issue);

    InventoryIssue updateIssue(Long issueId, InventoryIssue issue);

    List<InventoryIssue> getAllIssues();

    InventoryIssue getIssueById(Long issueId);

    InventoryIssue getIssueByNumber(String issueNumber);

    List<InventoryIssue> getIssueByStatus(IssueStatus status);

    List<InventoryIssue> getIssueByType(IssueType type);

    List<InventoryIssue> getIssueByInventory(Long inventoryId);

    List<InventoryIssue> getIssueByIssuedTo(Long issuedToId);

    List<InventoryIssue> getIssueByDate(LocalDate issueDate);

    void deleteIssue(Long issueId);

}