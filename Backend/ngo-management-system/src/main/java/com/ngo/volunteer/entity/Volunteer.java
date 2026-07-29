package com.ngo.volunteer.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "volunteers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Volunteer {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long volunteerId;


    @Column(nullable = false)
    private String firstName;


    @Column(nullable = false)
    private String lastName;


    @Column(unique = true)
    private String email;


    @Column(unique = true)
    private String mobile;


    private String gender;


    private String dateOfBirth;


    @Column(columnDefinition = "TEXT")
    private String address;


    private String city;


    private String state;


    private String pincode;


    private String education;


    private String occupation;


    private String skills;
    // Teaching, Medical, Management etc.


    private String availability;
    // WEEKDAY, WEEKEND, BOTH


    private String volunteerStatus;
    // ACTIVE, INACTIVE


    private LocalDateTime createdAt;


    private LocalDateTime updatedAt;



    @PrePersist
    public void onCreate(){

        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

    }



    @PreUpdate
    public void onUpdate(){

        updatedAt = LocalDateTime.now();

    }

}