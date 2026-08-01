package com.ngo.inventory.serviceIMPL;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.exception.ResourceNotFoundException;
import com.ngo.inventory.entity.InventoryIssue;
import com.ngo.inventory.entity.InventoryMaster;
import com.ngo.inventory.enums.IssueStatus;
import com.ngo.inventory.enums.IssueType;
import com.ngo.inventory.repository.InventoryIssueRepository;
import com.ngo.inventory.repository.InventoryMasterRepository;
import com.ngo.inventory.service.InventoryIssueService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryIssueServiceImpl implements InventoryIssueService {

    private final InventoryIssueRepository issueRepository;
    private final InventoryMasterRepository inventoryRepository;

    @Override
    public InventoryIssue createIssue(InventoryIssue issue) {

        InventoryMaster inventory = inventoryRepository.findById(
                issue.getInventory().getInventoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found"));

        if (inventory.getQuantity() < issue.getQuantity()) {
            throw new RuntimeException("Insufficient stock available.");
        }

        inventory.setQuantity(inventory.getQuantity() - issue.getQuantity());
        inventoryRepository.save(inventory);

        return issueRepository.save(issue);
    }

    @Override
    public InventoryIssue updateIssue(Long issueId, InventoryIssue issue) {

        InventoryIssue existing = getIssueById(issueId);

        existing.setIssueType(issue.getIssueType());
        existing.setIssuedToId(issue.getIssuedToId());
        existing.setIssuedToName(issue.getIssuedToName());
        existing.setQuantity(issue.getQuantity());
        existing.setIssueDate(issue.getIssueDate());
        existing.setPurpose(issue.getPurpose());
        existing.setApprovedBy(issue.getApprovedBy());
        existing.setApprovedDate(issue.getApprovedDate());
        existing.setIssuedBy(issue.getIssuedBy());
        existing.setRemarks(issue.getRemarks());
        existing.setStatus(issue.getStatus());
        existing.setUpdatedBy(issue.getUpdatedBy());

        return issueRepository.save(existing);
    }

    @Override
    public List<InventoryIssue> getAllIssues() {
        return issueRepository.findAll();
    }

    @Override
    public InventoryIssue getIssueById(Long issueId) {

        return issueRepository.findById(issueId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Issue not found"));
    }

    @Override
    public InventoryIssue getIssueByNumber(String issueNumber) {

        return issueRepository.findByIssueNumber(issueNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Issue not found"));
    }

    @Override
    public List<InventoryIssue> getIssueByStatus(IssueStatus status) {
        return issueRepository.findByStatus(status);
    }

    @Override
    public List<InventoryIssue> getIssueByType(IssueType type) {
        return issueRepository.findByIssueType(type);
    }

    @Override
    public List<InventoryIssue> getIssueByInventory(Long inventoryId) {
        return issueRepository.findByInventoryInventoryId(inventoryId);
    }

    @Override
    public List<InventoryIssue> getIssueByIssuedTo(Long issuedToId) {
        return issueRepository.findByIssuedToId(issuedToId);
    }

    @Override
    public List<InventoryIssue> getIssueByDate(LocalDate issueDate) {
        return issueRepository.findByIssueDate(issueDate);
    }

    @Override
    public void deleteIssue(Long issueId) {

        InventoryIssue issue = getIssueById(issueId);

        issueRepository.delete(issue);
    }

}