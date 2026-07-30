package com.ngo.document.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.document.entity.DocumentMaster;
import com.ngo.document.service.DocumentMasterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DocumentMasterController {

    private final DocumentMasterService documentService;

    @PostMapping
    public ResponseEntity<DocumentMaster> saveDocument(
            @Valid @RequestBody DocumentMaster document) {

        return new ResponseEntity<>(
                documentService.saveDocument(document),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DocumentMaster>> getAllDocuments() {

        return ResponseEntity.ok(documentService.getAllDocuments());
    }

    @GetMapping("/{documentId}")
    public ResponseEntity<DocumentMaster> getDocumentById(
            @PathVariable Integer documentId) {

        return ResponseEntity.ok(
                documentService.getDocumentById(documentId));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<DocumentMaster>> getDocumentsByCategory(
            @PathVariable Integer categoryId) {

        return ResponseEntity.ok(
                documentService.getDocumentsByCategory(categoryId));
    }

    @PutMapping("/{documentId}")
    public ResponseEntity<DocumentMaster> updateDocument(
            @PathVariable Integer documentId,
            @Valid @RequestBody DocumentMaster document) {

        return ResponseEntity.ok(
                documentService.updateDocument(documentId, document));
    }

    @DeleteMapping("/{documentId}")
    public ResponseEntity<String> deleteDocument(
            @PathVariable Integer documentId) {

        documentService.deleteDocument(documentId);

        return ResponseEntity.ok("Document deleted successfully.");
    }

}