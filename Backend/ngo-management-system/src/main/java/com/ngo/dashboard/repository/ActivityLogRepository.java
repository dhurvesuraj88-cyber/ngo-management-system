package com.ngo.dashboard.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.dashboard.entity.ActivityLog;


@Repository
public interface ActivityLogRepository 
        extends JpaRepository<ActivityLog, Long> {


    List<ActivityLog> findByModuleName(String moduleName);


    List<ActivityLog> findByUserId(Long userId);


    List<ActivityLog> findByStatus(String status);


    List<ActivityLog> findTop10ByOrderByActivityTimeDesc();

}