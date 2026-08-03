package com.ngo.management.repository;

import com.ngo.management.model.DocumentRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<DocumentRecord, Long> {
    List<DocumentRecord> findByCategory(String category);
}
