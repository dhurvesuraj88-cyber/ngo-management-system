package com.ngo.inventory.service;

import java.util.List;

import com.ngo.inventory.entity.BookInventory;

public interface BookInventoryService {

    // Create Book
    BookInventory saveBook(BookInventory bookInventory);

    // Get All Books
    List<BookInventory> getAllBooks();

    // Get Book By ID
    BookInventory getBookById(Long bookId);

    // Get Book By Inventory ID
    BookInventory getBookByInventoryId(Long inventoryId);

    // Get Book By ISBN
    BookInventory getBookByIsbn(String isbn);

    // Update Book
    BookInventory updateBook(Long bookId, BookInventory bookInventory);

    // Delete Book
    void deleteBook(Long bookId);
}