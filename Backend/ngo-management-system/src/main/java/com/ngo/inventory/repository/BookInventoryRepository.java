package com.ngo.inventory.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.inventory.entity.BookInventory;

@Repository
public interface BookInventoryRepository extends JpaRepository<BookInventory, Long> {

    // Find by Inventory ID
    Optional<BookInventory> findByInventory_InventoryId(Long inventoryId);

    // Check if ISBN already exists
    boolean existsByIsbn(String isbn);

    // Find by ISBN
    Optional<BookInventory> findByIsbn(String isbn);

    // Check duplicate book title
    boolean existsByBookTitleIgnoreCase(String bookTitle);

    // Find by book title
    Optional<BookInventory> findByBookTitleIgnoreCase(String bookTitle);
}