package com.ngo.complaint.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.complaint.entity.ComplaintActionLog;

@Repository
public interface ComplaintActionLogRepository extends JpaRepository<ComplaintActionLog, Long> {

    List<ComplaintActionLog> findByComplaintIdOrderByLogTimestampAsc(Long complaintId);
}
