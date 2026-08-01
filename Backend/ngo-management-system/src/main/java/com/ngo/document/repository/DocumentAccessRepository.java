package com.ngo.document.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.document.entity.DocumentAccess;
import com.ngo.document.enums.PermissionType;
import com.ngo.document.enums.RoleType;
import com.ngo.document.enums.Status;

@Repository
public interface DocumentAccessRepository extends JpaRepository<DocumentAccess, Integer> {

    List<DocumentAccess> findByDocumentDocumentId(Integer documentId);

    List<DocumentAccess> findByUserId(Integer userId);

    List<DocumentAccess> findByRoleName(RoleType roleName);

    List<DocumentAccess> findByPermission(PermissionType permission);

    List<DocumentAccess> findByStatus(Status status);

    Optional<DocumentAccess> findByDocumentDocumentIdAndUserIdAndPermission(
            Integer documentId,
            Integer userId,
            PermissionType permission);

    boolean existsByDocumentDocumentIdAndUserIdAndPermission(
            Integer documentId,
            Integer userId,
            PermissionType permission);
}