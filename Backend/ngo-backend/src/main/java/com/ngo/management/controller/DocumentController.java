package com.ngo.management.controller;

import com.ngo.management.model.DocumentRecord;
import com.ngo.management.repository.DocumentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "*")
public class DocumentController {

    private final DocumentRepository docRepo;

    public DocumentController(DocumentRepository docRepo) {
        this.docRepo = docRepo;
    }

    @GetMapping
    public List<DocumentRecord> getAllDocuments(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category) {
        List<DocumentRecord> list = docRepo.findAll();
        return list.stream()
                .filter(d -> category == null || category.equalsIgnoreCase("All") || d.getCategory().equalsIgnoreCase(category))
                .filter(d -> search == null || search.isBlank() ||
                        d.getTitle().toLowerCase().contains(search.toLowerCase()) ||
                        d.getCategory().toLowerCase().contains(search.toLowerCase()) ||
                        (d.getRelatedEntity() != null && d.getRelatedEntity().toLowerCase().contains(search.toLowerCase())))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentRecord> getDocumentById(@PathVariable Long id) {
        return docRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public DocumentRecord createDocument(@RequestBody DocumentRecord doc) {
        if (doc.getUploadDate() == null) {
            doc.setUploadDate(LocalDate.now());
        }
        if (doc.getStatus() == null) {
            doc.setStatus("Active");
        }
        return docRepo.save(doc);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocumentRecord> updateDocument(@PathVariable Long id, @RequestBody DocumentRecord details) {
        return docRepo.findById(id).map(doc -> {
            doc.setTitle(details.getTitle());
            doc.setCategory(details.getCategory());
            doc.setFileType(details.getFileType());
            doc.setFileSize(details.getFileSize());
            doc.setRelatedEntity(details.getRelatedEntity());
            doc.setUploadDate(details.getUploadDate() != null ? details.getUploadDate() : doc.getUploadDate());
            doc.setUploadedBy(details.getUploadedBy());
            doc.setFileUrl(details.getFileUrl());
            doc.setStatus(details.getStatus());
            return ResponseEntity.ok(docRepo.save(doc));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable Long id) {
        docRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
