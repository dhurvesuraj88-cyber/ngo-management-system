package com.ngo.volunteer.serviceImpl;




import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.volunteer.dto.request.VolunteerRequest;
import com.ngo.volunteer.dto.response.VolunteerResponse;
import com.ngo.volunteer.entity.Volunteer;
import com.ngo.volunteer.repository.VolunteerRepository;
import com.ngo.volunteer.service.VolunteerService;



@Service
public class VolunteerServiceImpl 
        implements VolunteerService {


    private final VolunteerRepository repository;



    public VolunteerServiceImpl(
            VolunteerRepository repository){

        this.repository = repository;

    }



    @Override
    public VolunteerResponse createVolunteer(
            VolunteerRequest request){


        Volunteer volunteer =
                new Volunteer();


        volunteer.setFirstName(
                request.getFirstName());

        volunteer.setLastName(
                request.getLastName());

        volunteer.setEmail(
                request.getEmail());

        volunteer.setMobile(
                request.getMobile());

        volunteer.setGender(
                request.getGender());

        volunteer.setDateOfBirth(
                request.getDateOfBirth());

        volunteer.setAddress(
                request.getAddress());

        volunteer.setCity(
                request.getCity());

        volunteer.setState(
                request.getState());

        volunteer.setPincode(
                request.getPincode());

        volunteer.setEducation(
                request.getEducation());

        volunteer.setOccupation(
                request.getOccupation());

        volunteer.setSkills(
                request.getSkills());

        volunteer.setAvailability(
                request.getAvailability());

        volunteer.setVolunteerStatus(
                request.getVolunteerStatus());



        Volunteer saved =
                repository.save(volunteer);



        return mapToResponse(saved);

    }




    @Override
    public VolunteerResponse getVolunteerById(
            Long id){


        Volunteer volunteer =
                repository.findById(id)
                .orElseThrow(
                ()->new RuntimeException(
                "Volunteer Not Found"));


        return mapToResponse(volunteer);

    }





    @Override
    public List<VolunteerResponse> getAllVolunteers(){


        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

    }





    @Override
    public VolunteerResponse updateVolunteer(
            Long id,
            VolunteerRequest request){


        Volunteer volunteer =
                repository.findById(id)
                .orElseThrow(
                ()->new RuntimeException(
                "Volunteer Not Found"));



        volunteer.setFirstName(
                request.getFirstName());

        volunteer.setLastName(
                request.getLastName());

        volunteer.setEmail(
                request.getEmail());

        volunteer.setMobile(
                request.getMobile());

        volunteer.setSkills(
                request.getSkills());

        volunteer.setAvailability(
                request.getAvailability());

        volunteer.setVolunteerStatus(
                request.getVolunteerStatus());


        return mapToResponse(
                repository.save(volunteer));

    }





    @Override
    public void deleteVolunteer(Long id){

        repository.deleteById(id);

    }






    private VolunteerResponse mapToResponse(
            Volunteer data){


        VolunteerResponse response =
                new VolunteerResponse();


        response.setVolunteerId(
                data.getVolunteerId());

        response.setFirstName(
                data.getFirstName());

        response.setLastName(
                data.getLastName());

        response.setEmail(
                data.getEmail());

        response.setMobile(
                data.getMobile());

        response.setGender(
                data.getGender());

        response.setDateOfBirth(
                data.getDateOfBirth());

        response.setAddress(
                data.getAddress());

        response.setCity(
                data.getCity());

        response.setState(
                data.getState());

        response.setPincode(
                data.getPincode());

        response.setEducation(
                data.getEducation());

        response.setOccupation(
                data.getOccupation());

        response.setSkills(
                data.getSkills());

        response.setAvailability(
                data.getAvailability());

        response.setVolunteerStatus(
                data.getVolunteerStatus());

        response.setCreatedAt(
                data.getCreatedAt());

        response.setUpdatedAt(
                data.getUpdatedAt());


        return response;

    }

}