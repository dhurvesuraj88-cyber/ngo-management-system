package com.ngo.inventory.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ngo.inventory.entity.InventoryMaster;
import com.ngo.inventory.enums.InventoryCategory;
import com.ngo.inventory.enums.InventoryStatus;

@Repository
public interface InventoryMasterRepository extends JpaRepository<InventoryMaster, Long> {


    // Check duplicate inventory code
    boolean existsByInventoryCode(String inventoryCode);


    // Find inventory by unique code
    Optional<InventoryMaster> findByInventoryCode(String inventoryCode);


    // Get inventory based on category
    List<InventoryMaster> findByCategory(InventoryCategory category);


    // Get active inventory
    List<InventoryMaster> findByStatus(InventoryStatus status);


    // Search inventory by name/code/category
    @Query("""
           SELECT i FROM InventoryMaster i
           WHERE LOWER(i.inventoryCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(i.subCategory) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(i.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
           """)
    List<InventoryMaster> searchInventory(
            @Param("keyword") String keyword
    );


    // Low stock inventory alert
    @Query("""
           SELECT i FROM InventoryMaster i
           WHERE i.quantity <= i.reorderLevel
           AND i.status = 'ACTIVE'
           """)
    List<InventoryMaster> findLowStockInventory();


    // Out of stock items
    @Query("""
           SELECT i FROM InventoryMaster i
           WHERE i.quantity = 0
           AND i.status = 'ACTIVE'
           """)
    List<InventoryMaster> findOutOfStockItems();


    // Donation based inventory
    List<InventoryMaster> findByDonationFlag(Boolean donationFlag);


    // Items requiring expiry tracking
    List<InventoryMaster> findByExpiryRequired(Boolean expiryRequired);


    // Supplier wise inventory
    List<InventoryMaster> findBySupplierName(String supplierName);


    // Inventory count by category (Dashboard)
    @Query("""
           SELECT COUNT(i)
           FROM InventoryMaster i
           WHERE i.category = :category
           AND i.status = 'ACTIVE'
           """)
    Long countByCategory(
            @Param("category") InventoryCategory category
    );


    // Total available quantity
    @Query("""
           SELECT SUM(i.quantity)
           FROM InventoryMaster i
           WHERE i.status = 'ACTIVE'
           """)
    Integer getTotalAvailableQuantity();


    // Inventory dashboard summary
    @Query("""
           SELECT i.category, COUNT(i)
           FROM InventoryMaster i
           WHERE i.status='ACTIVE'
           GROUP BY i.category
           """)
    List<Object[]> getInventorySummary();


}