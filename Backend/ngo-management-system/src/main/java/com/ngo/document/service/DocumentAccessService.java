package com.ngo.document.service;

import java.util.List;

import com.ngo.document.entity.DocumentAccess;
import com.ngo.document.enums.PermissionType;
import com.ngo.document.enums.RoleType;
import com.ngo.document.enums.Status;

public interface DocumentAccessService {

    DocumentAccess createAccess(DocumentAccess access);

    List<DocumentAccess> getAllAccess();

    DocumentAccess getAccessById(Integer accessId);

    DocumentAccess updateAccess(Integer accessId, DocumentAccess access);

    void deleteAccess(Integer accessId);

    List<DocumentAccess> getAccessByDocument(Integer documentId);

    List<DocumentAccess> getAccessByUser(Integer userId);

    List<DocumentAccess> getAccessByRole(RoleType roleName);

    List<DocumentAccess> getAccessByPermission(PermissionType permission);

    List<DocumentAccess> getAccessByStatus(Status status);

    boolean existsAccess(Integer documentId,
                         Integer userId,
                         PermissionType permission);
}