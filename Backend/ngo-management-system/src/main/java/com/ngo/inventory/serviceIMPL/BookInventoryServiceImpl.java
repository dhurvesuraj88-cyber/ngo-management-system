package com.ngo.inventory.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.inventory.entity.BookInventory;
import com.ngo.inventory.repository.BookInventoryRepository;
import com.ngo.inventory.service.BookInventoryService;
import com.ngo.inventory.repository.InventoryMasterRepository;
import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class BookInventoryServiceImpl implements BookInventoryService {

    private final BookInventoryRepository bookRepository;
    private final InventoryMasterRepository inventoryRepository;

    @Override
    public BookInventory saveBook(BookInventory bookInventory) {

        inventoryRepository.findById(bookInventory.getInventory().getInventoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inventory not found with id : " + bookInventory.getInventory().getInventoryId()));

        if (bookRepository.findByInventory_InventoryId(
                bookInventory.getInventory().getInventoryId()).isPresent()) {
            throw new DuplicateResourceException("Book already exists for this inventory.");
        }

        if (bookInventory.getIsbn() != null && !bookInventory.getIsbn().trim().isEmpty()) {

            if (bookRepository.existsByIsbn(bookInventory.getIsbn())) {
                throw new DuplicateResourceException("Book already exists with ISBN : " + bookInventory.getIsbn());
            }
        }

        return bookRepository.save(bookInventory);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookInventory> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public BookInventory getBookById(Long bookId) {

        return bookRepository.findById(bookId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with id : " + bookId));
    }

    @Override
    @Transactional(readOnly = true)
    public BookInventory getBookByInventoryId(Long inventoryId) {

        return bookRepository.findByInventory_InventoryId(inventoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found for inventory id : " + inventoryId));
    }

    @Override
    @Transactional(readOnly = true)
    public BookInventory getBookByIsbn(String isbn) {

        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with ISBN : " + isbn));
    }

    @Override
    public BookInventory updateBook(Long bookId, BookInventory bookInventory) {

        BookInventory existingBook = getBookById(bookId);

        inventoryRepository.findById(bookInventory.getInventory().getInventoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inventory not found with id : " + bookInventory.getInventory().getInventoryId()));

        existingBook.setInventory(bookInventory.getInventory());
        existingBook.setBookTitle(bookInventory.getBookTitle());
        existingBook.setAuthor(bookInventory.getAuthor());
        existingBook.setPublisher(bookInventory.getPublisher());
        existingBook.setIsbn(bookInventory.getIsbn());
        existingBook.setEdition(bookInventory.getEdition());
        existingBook.setLanguage(bookInventory.getLanguage());
        existingBook.setPublicationYear(bookInventory.getPublicationYear());
        existingBook.setBookStatus(bookInventory.getBookStatus());
        existingBook.setRemarks(bookInventory.getRemarks());

        return bookRepository.save(existingBook);
    }

    @Override
    public void deleteBook(Long bookId) {

        BookInventory existingBook = getBookById(bookId);

        bookRepository.delete(existingBook);
    }
}