package com.ngo.dashboard.serviceIMPL;


import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.dashboard.entity.ActivityLog;
import com.ngo.dashboard.repository.ActivityLogRepository;
import com.ngo.dashboard.service.ActivityLogService;

import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class ActivityLogServiceImpl 
        implements ActivityLogService {


    private final ActivityLogRepository activityRepository;



    @Override
    public ActivityLog createActivity(
            ActivityLog activityLog) {

        return activityRepository.save(activityLog);
    }




    @Override
    public List<ActivityLog> getAllActivities() {

        return activityRepository.findAll();
    }





    @Override
    public ActivityLog getActivityById(Long id) {


        return activityRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                       "Activity not found with id : " + id
                    )
                );
    }





    @Override
    public void deleteActivity(Long id) {


        ActivityLog activity = getActivityById(id);

        activityRepository.delete(activity);
    }





    @Override
    public List<ActivityLog> getRecentActivities() {


        return activityRepository
                .findTop10ByOrderByActivityTimeDesc();
    }





    @Override
    public List<ActivityLog> getActivitiesByModule(
            String moduleName) {


        return activityRepository
                .findByModuleName(moduleName);
    }





    @Override
    public List<ActivityLog> getActivitiesByUser(
            Long userId) {


        return activityRepository
                .findByUserId(userId);
    }

}