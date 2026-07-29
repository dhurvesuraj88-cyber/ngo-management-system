package com.ngo.volunteer.controller;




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

import com.ngo.volunteer.dto.request.VolunteerRequest;
import com.ngo.volunteer.dto.response.VolunteerResponse;
import com.ngo.volunteer.service.VolunteerService;



@RestController
@RequestMapping("/api/volunteers")
public class VolunteerController {


    private final VolunteerService service;



    public VolunteerController(
            VolunteerService service){

        this.service = service;

    }





    @PostMapping
    public ResponseEntity<VolunteerResponse> create(
            @RequestBody VolunteerRequest request){


        return ResponseEntity.ok(
                service.createVolunteer(request));

    }





    @GetMapping("/{id}")
    public ResponseEntity<VolunteerResponse> getById(
            @PathVariable Long id){


        return ResponseEntity.ok(
                service.getVolunteerById(id));

    }





    @GetMapping
    public ResponseEntity<List<VolunteerResponse>> getAll(){


        return ResponseEntity.ok(
                service.getAllVolunteers());

    }





    @PutMapping("/{id}")
    public ResponseEntity<VolunteerResponse> update(
            @PathVariable Long id,
            @RequestBody VolunteerRequest request){


        return ResponseEntity.ok(
                service.updateVolunteer(id,request));

    }





    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id){


        service.deleteVolunteer(id);


        return ResponseEntity.ok(
        "Volunteer Deleted Successfully");

    }

}