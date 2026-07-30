package com.ngo.document.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.document.entity.DocumentCategory;
import com.ngo.document.service.DocumentCategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/document-categories")
@RequiredArgsConstructor
@CrossOrigin("*")
public class DocumentCategoryController {

    private final DocumentCategoryService categoryService;

    @PostMapping
    public ResponseEntity<DocumentCategory> saveCategory(
            @RequestBody DocumentCategory category) {

        return new ResponseEntity<>(
                categoryService.saveCategory(category),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DocumentCategory>> getAllCategories() {

        return ResponseEntity.ok(
                categoryService.getAllCategories());
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<DocumentCategory> getCategoryById(
            @PathVariable Integer categoryId) {

        return ResponseEntity.ok(
                categoryService.getCategoryById(categoryId));
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<DocumentCategory> updateCategory(
            @PathVariable Integer categoryId,
            @RequestBody DocumentCategory category) {

        return ResponseEntity.ok(
                categoryService.updateCategory(categoryId, category));
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<String> deleteCategory(
            @PathVariable Integer categoryId) {

        categoryService.deleteCategory(categoryId);

        return ResponseEntity.ok("Document Category deleted successfully.");
    }
}