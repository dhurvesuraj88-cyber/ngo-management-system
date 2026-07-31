package com.ngo.dashboard.service;

import java.util.List;

import com.ngo.dashboard.entity.ActivityLog;


public interface ActivityLogService {


    ActivityLog createActivity(ActivityLog activityLog);


    List<ActivityLog> getAllActivities();


    ActivityLog getActivityById(Long id);


    void deleteActivity(Long id);


    List<ActivityLog> getRecentActivities();


    List<ActivityLog> getActivitiesByModule(
            String moduleName
    );


    List<ActivityLog> getActivitiesByUser(
            Long userId
    );

}