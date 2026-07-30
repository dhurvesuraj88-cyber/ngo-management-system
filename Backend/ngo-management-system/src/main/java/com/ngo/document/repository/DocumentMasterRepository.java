package com.ngo.document.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.document.entity.DocumentMaster;
import com.ngo.document.enums.Status;

@Repository
public interface DocumentMasterRepository extends JpaRepository<DocumentMaster, Integer> {

    Optional<DocumentMaster> findByDocumentName(String documentName);

    boolean existsByDocumentName(String documentName);

    List<DocumentMaster> findByStatus(Status status);

    List<DocumentMaster> findByCategoryCategoryId(Integer categoryId);

}