package com.ngo.inventory.service;

import java.time.LocalDate;
import java.util.List;

import com.ngo.inventory.entity.InventoryReturn;
import com.ngo.inventory.enums.ReturnCondition;
import com.ngo.inventory.enums.ReturnStatus;

public interface InventoryReturnService {

    InventoryReturn createReturn(InventoryReturn inventoryReturn);

    InventoryReturn updateReturn(Long returnId, InventoryReturn inventoryReturn);

    List<InventoryReturn> getAllReturns();

    InventoryReturn getReturnById(Long returnId);

    InventoryReturn getReturnByNumber(String returnNumber);

    List<InventoryReturn> getReturnsByStatus(ReturnStatus status);

    List<InventoryReturn> getReturnsByCondition(ReturnCondition condition);

    List<InventoryReturn> getReturnsByIssue(Long issueId);

    List<InventoryReturn> getReturnsByReturnedBy(Long returnedBy);

    List<InventoryReturn> getReturnsByDate(LocalDate returnDate);

    void deleteReturn(Long returnId);

}