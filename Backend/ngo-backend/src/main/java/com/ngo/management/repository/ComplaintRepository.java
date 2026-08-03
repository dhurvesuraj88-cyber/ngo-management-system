package com.ngo.management.repository;

import com.ngo.management.model.ComplaintRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<ComplaintRecord, Long> {
    List<ComplaintRecord> findByRecordType(String recordType);
}
