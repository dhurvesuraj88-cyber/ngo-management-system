package com.ngo.document.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.document.entity.DocumentVersion;
import com.ngo.document.enums.Status;
import com.ngo.document.service.DocumentVersionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/document-versions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DocumentVersionController {

    private final DocumentVersionService service;

    @PostMapping
    public ResponseEntity<DocumentVersion> createVersion(
            @Valid @RequestBody DocumentVersion version) {

        return new ResponseEntity<>(
                service.createVersion(version),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DocumentVersion>> getAllVersions() {

        return ResponseEntity.ok(service.getAllVersions());
    }

    @GetMapping("/{versionId}")
    public ResponseEntity<DocumentVersion> getVersionById(
            @PathVariable Integer versionId) {

        return ResponseEntity.ok(
                service.getVersionById(versionId));
    }

    @PutMapping("/{versionId}")
    public ResponseEntity<DocumentVersion> updateVersion(
            @PathVariable Integer versionId,
            @Valid @RequestBody DocumentVersion version) {

        return ResponseEntity.ok(
                service.updateVersion(versionId, version));
    }

    @DeleteMapping("/{versionId}")
    public ResponseEntity<String> deleteVersion(
            @PathVariable Integer versionId) {

        service.deleteVersion(versionId);

        return ResponseEntity.ok(
                "Document Version deleted successfully.");
    }

    @GetMapping("/document/{documentId}")
    public ResponseEntity<List<DocumentVersion>>
            getVersionsByDocument(
            @PathVariable Integer documentId) {

        return ResponseEntity.ok(
                service.getVersionsByDocument(documentId));
    }

    @GetMapping("/document/{documentId}/latest")
    public ResponseEntity<DocumentVersion>
            getLatestVersion(
            @PathVariable Integer documentId) {

        return ResponseEntity.ok(
                service.getLatestVersion(documentId));
    }

    @GetMapping("/document/{documentId}/version/{versionNumber}")
    public ResponseEntity<DocumentVersion>
            getVersionByNumber(
            @PathVariable Integer documentId,
            @PathVariable Integer versionNumber) {

        return ResponseEntity.ok(
                service.getVersionByNumber(
                        documentId,
                        versionNumber));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<DocumentVersion>>
            getVersionsByStatus(
            @PathVariable Status status) {

        return ResponseEntity.ok(
                service.getVersionsByStatus(status));
    }

    @GetMapping("/search")
    public ResponseEntity<List<DocumentVersion>>
            searchVersionsByFileName(
            @RequestParam String fileName) {

        return ResponseEntity.ok(
                service.searchVersionsByFileName(fileName));
    }

    @GetMapping("/exists")
    public ResponseEntity<Boolean> existsVersion(
            @RequestParam Integer documentId,
            @RequestParam Integer versionNumber) {

        return ResponseEntity.ok(
                service.existsVersion(
                        documentId,
                        versionNumber));
    }
}