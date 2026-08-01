package com.ngo.donormanagment.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.donormanagment.entity.BirthdayReminder;



public interface BirthdayReminderRepository
        extends JpaRepository<BirthdayReminder, Long> {

}