package com.ngo.document.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.document.entity.DocumentAccess;
import com.ngo.document.enums.PermissionType;
import com.ngo.document.enums.RoleType;
import com.ngo.document.enums.Status;
import com.ngo.document.service.DocumentAccessService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/document-access")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DocumentAccessController {

    private final DocumentAccessService service;

    @PostMapping
    public ResponseEntity<DocumentAccess> createAccess(
            @Valid @RequestBody DocumentAccess access) {

        return new ResponseEntity<>(
                service.createAccess(access),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DocumentAccess>> getAllAccess() {

        return ResponseEntity.ok(service.getAllAccess());
    }

    @GetMapping("/{accessId}")
    public ResponseEntity<DocumentAccess> getAccessById(
            @PathVariable Integer accessId) {

        return ResponseEntity.ok(
                service.getAccessById(accessId));
    }

    @PutMapping("/{accessId}")
    public ResponseEntity<DocumentAccess> updateAccess(
            @PathVariable Integer accessId,
            @Valid @RequestBody DocumentAccess access) {

        return ResponseEntity.ok(
                service.updateAccess(accessId, access));
    }

    @DeleteMapping("/{accessId}")
    public ResponseEntity<String> deleteAccess(
            @PathVariable Integer accessId) {

        service.deleteAccess(accessId);

        return ResponseEntity.ok(
                "Document Access deleted successfully.");
    }

    @GetMapping("/document/{documentId}")
    public ResponseEntity<List<DocumentAccess>> getAccessByDocument(
            @PathVariable Integer documentId) {

        return ResponseEntity.ok(
                service.getAccessByDocument(documentId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<DocumentAccess>> getAccessByUser(
            @PathVariable Integer userId) {

        return ResponseEntity.ok(
                service.getAccessByUser(userId));
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<List<DocumentAccess>> getAccessByRole(
            @PathVariable RoleType role) {

        return ResponseEntity.ok(
                service.getAccessByRole(role));
    }

    @GetMapping("/permission/{permission}")
    public ResponseEntity<List<DocumentAccess>> getAccessByPermission(
            @PathVariable PermissionType permission) {

        return ResponseEntity.ok(
                service.getAccessByPermission(permission));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<DocumentAccess>> getAccessByStatus(
            @PathVariable Status status) {

        return ResponseEntity.ok(
                service.getAccessByStatus(status));
    }

    @GetMapping("/exists")
    public ResponseEntity<Boolean> existsAccess(
            @RequestParam Integer documentId,
            @RequestParam Integer userId,
            @RequestParam PermissionType permission) {

        return ResponseEntity.ok(
                service.existsAccess(
                        documentId,
                        userId,
                        permission));
    }
}