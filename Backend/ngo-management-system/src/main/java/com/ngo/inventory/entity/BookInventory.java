package com.ngo.inventory.entity;

import com.ngo.inventory.enums.BookStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "book_inventory_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private Long bookId;


    @NotNull(message = "Inventory is required")
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_id", nullable = false, unique = true)
    private InventoryMaster inventory;


    @NotBlank(message = "Book title is required")
    @Column(name = "book_title", nullable = false, length = 250)
    private String bookTitle;


    @NotBlank(message = "Author is required")
    @Column(name = "author", nullable = false, length = 200)
    private String author;


    @Column(name = "publisher", length = 200)
    private String publisher;


    @Column(name = "isbn", length = 30)
    private String isbn;


    @Column(name = "edition", length = 50)
    private String edition;


    @Column(name = "language", length = 100)
    private String language;
    
    @Column(name = "publication_year")
    private Integer publicationYear;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "book_status", length = 30)
    private BookStatus bookStatus;
    
    @Column(name = "remarks", length = 500)
    private String remarks;
}