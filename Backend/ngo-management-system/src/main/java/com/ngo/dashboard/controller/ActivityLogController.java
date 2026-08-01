package com.ngo.dashboard.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.ngo.dashboard.entity.ActivityLog;
import com.ngo.dashboard.service.ActivityLogService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/dash/activity-logs")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ActivityLogController {


    private final ActivityLogService activityService;




    @PostMapping
    public ResponseEntity<ActivityLog> createActivity(
            @RequestBody ActivityLog activityLog) {


        return new ResponseEntity<>(
                activityService.createActivity(activityLog),
                HttpStatus.CREATED
        );
    }





    @GetMapping
    public ResponseEntity<List<ActivityLog>> getAll(){


        return ResponseEntity.ok(
                activityService.getAllActivities()
        );
    }





    @GetMapping("/{id}")
    public ResponseEntity<ActivityLog> getById(
            @PathVariable Long id){


        return ResponseEntity.ok(
                activityService.getActivityById(id)
        );
    }





    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id){


        activityService.deleteActivity(id);


        return ResponseEntity.ok(
                "Activity deleted successfully"
        );
    }





    @GetMapping("/recent")
    public ResponseEntity<List<ActivityLog>> recent(){


        return ResponseEntity.ok(
                activityService.getRecentActivities()
        );
    }





    @GetMapping("/module/{moduleName}")
    public ResponseEntity<List<ActivityLog>> byModule(
            @PathVariable String moduleName){


        return ResponseEntity.ok(
                activityService.getActivitiesByModule(
                        moduleName
                )
        );
    }





    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ActivityLog>> byUser(
            @PathVariable Long userId){


        return ResponseEntity.ok(
                activityService.getActivitiesByUser(
                        userId
                )
        );
    }

}