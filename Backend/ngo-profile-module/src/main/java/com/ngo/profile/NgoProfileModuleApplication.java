package com.ngo.profile;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Bootstrap class for the NGO Profile module.
 *
 * <p>This module is one of several independently developed modules that
 * make up the larger Enterprise NGO Management System (Donor Management,
 * Donation Management, Fund Raising, Beneficiary Management, Volunteer
 * Management, Employee Management, Membership Management, Project
 * Management, Event Management, Inventory Management, Accounting
 * Management). It is designed to be run standalone during development
 * and integrated behind an API gateway / composed at deployment time.</p>
 */
@SpringBootApplication
public class NgoProfileModuleApplication {

    public static void main(String[] args) {
        SpringApplication.run(NgoProfileModuleApplication.class, args);
    }
}
