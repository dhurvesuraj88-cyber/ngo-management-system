package com.ngo.donormanagment.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.donormanagment.dto.BirthdayReminderRequest;
import com.ngo.donormanagment.dto.BirthdayReminderResponse;
import com.ngo.donormanagment.entity.BirthdayReminder;
import com.ngo.donormanagment.service.BirthdayReminderService;
 

@RestController
@RequestMapping("/api/birthday-reminders")
public class BirthdayReminderController {

    private final BirthdayReminderService service;

    public BirthdayReminderController(
            BirthdayReminderService service) {

        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BirthdayReminderResponse> create(
            @RequestBody BirthdayReminderRequest request) {

        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<BirthdayReminder>> getAll() {

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BirthdayReminder> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BirthdayReminderResponse> update(
            @PathVariable Long id,
            @RequestBody BirthdayReminderRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.ok("Reminder Deleted Successfully");
    }
}