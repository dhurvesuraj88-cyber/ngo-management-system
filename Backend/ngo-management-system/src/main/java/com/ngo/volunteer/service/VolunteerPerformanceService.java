package com.ngo.volunteer.service;

import java.util.List;

import com.ngo.volunteer.dto.request.VolunteerPerformanceRequest;
import com.ngo.volunteer.dto.response.VolunteerPerformanceResponse;





public interface VolunteerPerformanceService {

    VolunteerPerformanceResponse createPerformance(
            VolunteerPerformanceRequest request);

    VolunteerPerformanceResponse getPerformanceById(
            Long performanceId);

    List<VolunteerPerformanceResponse> getAllPerformance();

    List<VolunteerPerformanceResponse> getByVolunteerId(
            Long volunteerId);

    VolunteerPerformanceResponse updatePerformance(
            Long performanceId,
            VolunteerPerformanceRequest request);

    void deletePerformance(Long performanceId);

}