package com.ngo.inventory.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.inventory.entity.InventoryMaster;
import com.ngo.inventory.enums.InventoryCategory;
import com.ngo.inventory.enums.InventoryStatus;
import com.ngo.inventory.repository.InventoryMasterRepository;
import com.ngo.inventory.service.InventoryMasterService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class InventoryMasterServiceImpl implements InventoryMasterService {


    private final InventoryMasterRepository inventoryRepository;


    @Override
    public InventoryMaster createInventory(InventoryMaster inventory) {

        if (inventoryRepository
                .existsByInventoryCode(inventory.getInventoryCode())) {

            throw new DuplicateResourceException(
                    "Inventory code already exists : "
                    + inventory.getInventoryCode()
            );
        }

        return inventoryRepository.save(inventory);
    }



    @Override
    public InventoryMaster updateInventory(
            Long inventoryId,
            InventoryMaster inventory) {


        InventoryMaster existing =
                inventoryRepository.findById(inventoryId)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Inventory not found with id : "
                        + inventoryId
                    )
                );


        existing.setCategory(inventory.getCategory());
        existing.setSubCategory(inventory.getSubCategory());
        existing.setDescription(inventory.getDescription());
        existing.setQuantity(inventory.getQuantity());
        existing.setUnit(inventory.getUnit());
        existing.setMinimumStock(inventory.getMinimumStock());
        existing.setMaximumStock(inventory.getMaximumStock());
        existing.setReorderLevel(inventory.getReorderLevel());
        existing.setPurchasePrice(inventory.getPurchasePrice());
        existing.setDonationFlag(inventory.getDonationFlag());
        existing.setSupplierName(inventory.getSupplierName());
        existing.setExpiryRequired(inventory.getExpiryRequired());
        existing.setStatus(inventory.getStatus());
        existing.setUpdatedBy(inventory.getUpdatedBy());


        return inventoryRepository.save(existing);
    }




    @Override
    public List<InventoryMaster> getAllInventory() {

        return inventoryRepository.findAll();
    }




    @Override
    public InventoryMaster getInventoryById(Long inventoryId) {

        return inventoryRepository.findById(inventoryId)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Inventory not found with id : "
                        + inventoryId
                    )
                );
    }





    @Override
    public InventoryMaster getByInventoryCode(String inventoryCode) {

        return inventoryRepository
                .findByInventoryCode(inventoryCode)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Inventory not found with code : "
                        + inventoryCode
                    )
                );
    }





    @Override
    public void deleteInventory(Long inventoryId) {


        InventoryMaster inventory =
                getInventoryById(inventoryId);


        // Soft delete for enterprise system
        inventory.setStatus(InventoryStatus.INACTIVE);

        inventoryRepository.save(inventory);
    }






    @Override
    public List<InventoryMaster> getInventoryByCategory(
            InventoryCategory category) {

        return inventoryRepository
                .findByCategory(category);
    }






    @Override
    public List<InventoryMaster> getInventoryByStatus(
            InventoryStatus status) {

        return inventoryRepository
                .findByStatus(status);
    }






    @Override
    public List<InventoryMaster> searchInventory(
            String keyword) {


        return inventoryRepository
                .searchInventory(keyword);
    }






    @Override
    public List<InventoryMaster> getLowStockInventory() {

        return inventoryRepository
                .findLowStockInventory();
    }






    @Override
    public List<InventoryMaster> getOutOfStockItems() {

        return inventoryRepository
                .findOutOfStockItems();
    }






    @Override
    public List<InventoryMaster> getDonationInventory() {

        return inventoryRepository
                .findByDonationFlag(true);
    }






    @Override
    public List<InventoryMaster> getExpiryRequiredInventory() {

        return inventoryRepository
                .findByExpiryRequired(true);
    }






    @Override
    public List<Object[]> getInventorySummary() {

        return inventoryRepository
                .getInventorySummary();
    }






    @Override
    public Integer getTotalAvailableQuantity() {

        Integer total =
                inventoryRepository
                .getTotalAvailableQuantity();


        return total == null ? 0 : total;
    }

}