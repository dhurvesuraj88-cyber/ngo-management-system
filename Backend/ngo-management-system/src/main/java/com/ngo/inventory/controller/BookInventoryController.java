package com.ngo.inventory.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.inventory.entity.BookInventory;
import com.ngo.inventory.service.BookInventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/book-inventory")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class BookInventoryController {

    private final BookInventoryService service;

    // Create Book
    @PostMapping
    public ResponseEntity<BookInventory> saveBook(@RequestBody BookInventory bookInventory) {
        return new ResponseEntity<>(service.saveBook(bookInventory), HttpStatus.CREATED);
    }

    // Get All Books
    @GetMapping
    public ResponseEntity<List<BookInventory>> getAllBooks() {
        return ResponseEntity.ok(service.getAllBooks());
    }

    // Get Book By ID
    @GetMapping("/{bookId}")
    public ResponseEntity<BookInventory> getBookById(@PathVariable Long bookId) {
        return ResponseEntity.ok(service.getBookById(bookId));
    }

    // Get Book By Inventory ID
    @GetMapping("/inventory/{inventoryId}")
    public ResponseEntity<BookInventory> getBookByInventoryId(@PathVariable Long inventoryId) {
        return ResponseEntity.ok(service.getBookByInventoryId(inventoryId));
    }

    // Get Book By ISBN
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookInventory> getBookByIsbn(@PathVariable String isbn) {
        return ResponseEntity.ok(service.getBookByIsbn(isbn));
    }

    // Update Book
    @PutMapping("/{bookId}")
    public ResponseEntity<BookInventory> updateBook(
            @PathVariable Long bookId,
            @RequestBody BookInventory bookInventory) {

        return ResponseEntity.ok(service.updateBook(bookId, bookInventory));
    }

    // Delete Book
    @DeleteMapping("/{bookId}")
    public ResponseEntity<String> deleteBook(@PathVariable Long bookId) {

        service.deleteBook(bookId);
        return ResponseEntity.ok("Book deleted successfully.");
    }
}