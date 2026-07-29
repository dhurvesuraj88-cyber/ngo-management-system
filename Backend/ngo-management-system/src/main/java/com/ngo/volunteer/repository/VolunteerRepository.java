package com.ngo.volunteer.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.volunteer.entity.Volunteer;




@Repository
public interface VolunteerRepository 
        extends JpaRepository<Volunteer, Long>{


    Volunteer findByEmail(String email);


    Volunteer findByMobile(String mobile);

}