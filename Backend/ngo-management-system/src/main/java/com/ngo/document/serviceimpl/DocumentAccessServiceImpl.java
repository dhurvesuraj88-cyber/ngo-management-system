package com.ngo.document.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.document.entity.DocumentAccess;
import com.ngo.document.entity.DocumentMaster;
import com.ngo.document.enums.PermissionType;
import com.ngo.document.enums.RoleType;
import com.ngo.document.enums.Status;
import com.ngo.document.repository.DocumentAccessRepository;
import com.ngo.document.repository.DocumentMasterRepository;
import com.ngo.document.service.DocumentAccessService;
import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DocumentAccessServiceImpl implements DocumentAccessService {

    private final DocumentAccessRepository accessRepository;
    private final DocumentMasterRepository documentRepository;

    @Override
    public DocumentAccess createAccess(DocumentAccess access) {

        DocumentMaster document = documentRepository.findById(
                access.getDocument().getDocumentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Document not found."));

        if (accessRepository.existsByDocumentDocumentIdAndUserIdAndPermission(
                document.getDocumentId(),
                access.getUserId(),
                access.getPermission())) {

            throw new DuplicateResourceException(
                    "Access permission already exists.");
        }

        access.setDocument(document);

        return accessRepository.save(access);
    }

    @Override
    public List<DocumentAccess> getAllAccess() {
        return accessRepository.findAll();
    }

    @Override
    public DocumentAccess getAccessById(Integer accessId) {

        return accessRepository.findById(accessId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Document Access not found."));
    }

    @Override
    public DocumentAccess updateAccess(Integer accessId,
                                       DocumentAccess access) {

        DocumentAccess existing = getAccessById(accessId);

        DocumentMaster document = documentRepository.findById(
                access.getDocument().getDocumentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Document not found."));

        existing.setDocument(document);
        existing.setUserId(access.getUserId());
        existing.setRoleName(access.getRoleName());
        existing.setPermission(access.getPermission());
        existing.setStatus(access.getStatus());

        return accessRepository.save(existing);
    }

    @Override
    public void deleteAccess(Integer accessId) {

        DocumentAccess access = getAccessById(accessId);

        accessRepository.delete(access);
    }

    @Override
    public List<DocumentAccess> getAccessByDocument(Integer documentId) {
        return accessRepository.findByDocumentDocumentId(documentId);
    }

    @Override
    public List<DocumentAccess> getAccessByUser(Integer userId) {
        return accessRepository.findByUserId(userId);
    }

    @Override
    public List<DocumentAccess> getAccessByRole(RoleType roleName) {
        return accessRepository.findByRoleName(roleName);
    }

    @Override
    public List<DocumentAccess> getAccessByPermission(PermissionType permission) {
        return accessRepository.findByPermission(permission);
    }

    @Override
    public List<DocumentAccess> getAccessByStatus(Status status) {
        return accessRepository.findByStatus(status);
    }

    @Override
    public boolean existsAccess(Integer documentId,
                                Integer userId,
                                PermissionType permission) {

        return accessRepository
                .existsByDocumentDocumentIdAndUserIdAndPermission(
                        documentId,
                        userId,
                        permission);
    }
}