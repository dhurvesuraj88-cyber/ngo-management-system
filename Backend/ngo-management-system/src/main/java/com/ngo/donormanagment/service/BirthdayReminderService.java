package com.ngo.donormanagment.service;

import java.util.List;

import com.ngo.donormanagment.dto.BirthdayReminderRequest;
import com.ngo.donormanagment.dto.BirthdayReminderResponse;
import com.ngo.donormanagment.entity.BirthdayReminder;

public interface BirthdayReminderService {

    // Create Reminder
    BirthdayReminderResponse create(BirthdayReminderRequest request);

    // Get All Reminders
    List<BirthdayReminder> getAll();

    // Get Reminder By ID
    BirthdayReminder getById(Long id);

    // Update Reminder
    BirthdayReminderResponse update(Long id, BirthdayReminderRequest request);

    // Delete Reminder
    void delete(Long id);
}