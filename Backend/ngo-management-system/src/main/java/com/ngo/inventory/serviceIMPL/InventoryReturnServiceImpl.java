package com.ngo.inventory.serviceIMPL;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.exception.ResourceNotFoundException;
import com.ngo.inventory.entity.InventoryIssue;
import com.ngo.inventory.entity.InventoryMaster;
import com.ngo.inventory.entity.InventoryReturn;
import com.ngo.inventory.enums.ReturnCondition;
import com.ngo.inventory.enums.ReturnStatus;

import com.ngo.inventory.repository.InventoryIssueRepository;
import com.ngo.inventory.repository.InventoryMasterRepository;
import com.ngo.inventory.repository.InventoryReturnRepository;
import com.ngo.inventory.service.InventoryReturnService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryReturnServiceImpl implements InventoryReturnService {

    private final InventoryReturnRepository returnRepository;
    private final InventoryIssueRepository issueRepository;
    private final InventoryMasterRepository inventoryRepository;

    @Override
    public InventoryReturn createReturn(InventoryReturn inventoryReturn) {

        InventoryIssue issue = issueRepository.findById(
                inventoryReturn.getInventoryIssue().getIssueId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory Issue not found"));

        InventoryMaster inventory = issue.getInventory();

        if (inventoryReturn.getReturnQuantity() > issue.getQuantity()) {
            throw new RuntimeException("Return quantity cannot exceed issued quantity.");
        }

        inventory.setQuantity(
                inventory.getQuantity() + inventoryReturn.getReturnQuantity());

        inventoryRepository.save(inventory);

        return returnRepository.save(inventoryReturn);
    }

    @Override
    public InventoryReturn updateReturn(Long returnId,
                                        InventoryReturn inventoryReturn) {

        InventoryReturn existing = getReturnById(returnId);

        existing.setReturnedBy(inventoryReturn.getReturnedBy());
        existing.setReturnedByName(inventoryReturn.getReturnedByName());
        existing.setReturnQuantity(inventoryReturn.getReturnQuantity());
        existing.setReturnDate(inventoryReturn.getReturnDate());
        existing.setReturnCondition(inventoryReturn.getReturnCondition());
        existing.setStatus(inventoryReturn.getStatus());
        existing.setReceivedBy(inventoryReturn.getReceivedBy());
        existing.setReceivedByName(inventoryReturn.getReceivedByName());
        existing.setReceivedDate(inventoryReturn.getReceivedDate());
        existing.setReturnReason(inventoryReturn.getReturnReason());
        existing.setInspectionRemarks(inventoryReturn.getInspectionRemarks());
        existing.setRemarks(inventoryReturn.getRemarks());
        existing.setUpdatedBy(inventoryReturn.getUpdatedBy());

        return returnRepository.save(existing);
    }

    @Override
    public List<InventoryReturn> getAllReturns() {
        return returnRepository.findAll();
    }

    @Override
    public InventoryReturn getReturnById(Long returnId) {

        return returnRepository.findById(returnId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Return not found"));
    }

    @Override
    public InventoryReturn getReturnByNumber(String returnNumber) {

        return returnRepository.findByReturnNumber(returnNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Return not found"));
    }

    @Override
    public List<InventoryReturn> getReturnsByStatus(ReturnStatus status) {
        return returnRepository.findByStatus(status);
    }

    @Override
    public List<InventoryReturn> getReturnsByCondition(ReturnCondition condition) {
        return returnRepository.findByReturnCondition(condition);
    }

    @Override
    public List<InventoryReturn> getReturnsByIssue(Long issueId) {
        return returnRepository.findByInventoryIssueIssueId(issueId);
    }

    @Override
    public List<InventoryReturn> getReturnsByReturnedBy(Long returnedBy) {
        return returnRepository.findByReturnedBy(returnedBy);
    }

    @Override
    public List<InventoryReturn> getReturnsByDate(LocalDate returnDate) {
        return returnRepository.findByReturnDate(returnDate);
    }

    @Override
    public void deleteReturn(Long returnId) {

        InventoryReturn inventoryReturn = getReturnById(returnId);

        returnRepository.delete(inventoryReturn);
    }

}