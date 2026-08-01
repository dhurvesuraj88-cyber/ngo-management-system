package com.ngo.dashboard.controller;


import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.ngo.dashboard.entity.EventMaster;
import com.ngo.dashboard.service.EventDashService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/dash/events")
@RequiredArgsConstructor
@CrossOrigin("*")
public class EventDashController {


    private final EventDashService eventService;



    @PostMapping
    public ResponseEntity<EventMaster> createEvent(
            @RequestBody EventMaster event) {

        return new ResponseEntity<>(
                eventService.createEvent(event),
                HttpStatus.CREATED
        );
    }




    @GetMapping
    public ResponseEntity<List<EventMaster>> getAllEvents(){

        return ResponseEntity.ok(
                eventService.getAllEvents()
        );
    }




    @GetMapping("/{id}")
    public ResponseEntity<EventMaster> getEventById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                eventService.getEventById(id)
        );
    }





    @PutMapping("/{id}")
    public ResponseEntity<EventMaster> updateEvent(
            @PathVariable Long id,
            @RequestBody EventMaster event){

        return ResponseEntity.ok(
                eventService.updateEvent(id,event)
        );
    }





    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEvent(
            @PathVariable Long id){

        eventService.deleteEvent(id);

        return ResponseEntity.ok(
                "Event deleted successfully"
        );
    }





    @GetMapping("/upcoming")
    public ResponseEntity<List<EventMaster>> getUpcomingEvents(){

        return ResponseEntity.ok(
                eventService.getUpcomingEvents()
        );
    }





    @GetMapping("/date-range")
    public ResponseEntity<List<EventMaster>> getEventsByDateRange(
            
            @RequestParam 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate){

        return ResponseEntity.ok(
                eventService.getEventsByDateRange(
                        startDate,
                        endDate
                )
        );
    }

}