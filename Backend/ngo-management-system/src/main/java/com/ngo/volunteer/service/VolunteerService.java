package com.ngo.volunteer.service;


import java.util.List;

import com.ngo.volunteer.dto.request.VolunteerRequest;
import com.ngo.volunteer.dto.response.VolunteerResponse;





public interface VolunteerService {


    VolunteerResponse createVolunteer(
            VolunteerRequest request);



    VolunteerResponse getVolunteerById(
            Long id);



    List<VolunteerResponse> getAllVolunteers();



    VolunteerResponse updateVolunteer(
            Long id,
            VolunteerRequest request);



    void deleteVolunteer(Long id);


}