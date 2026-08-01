package com.ngo.volunteer.serviceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.volunteer.dto.request.VolunteerPerformanceRequest;
import com.ngo.volunteer.dto.response.VolunteerPerformanceResponse;
import com.ngo.volunteer.entity.VolunteerPerformance;
import com.ngo.volunteer.repository.VolunteerPerformanceRepository;
import com.ngo.volunteer.service.VolunteerPerformanceService;

@Service
public class VolunteerPerformanceServiceImpl
        implements VolunteerPerformanceService {

    private final VolunteerPerformanceRepository repository;

    public VolunteerPerformanceServiceImpl(
            VolunteerPerformanceRepository repository) {

        this.repository = repository;
    }

    @Override
    public VolunteerPerformanceResponse createPerformance(
            VolunteerPerformanceRequest request) {

        VolunteerPerformance performance =
                new VolunteerPerformance();

        performance.setVolunteerId(request.getVolunteerId());
        performance.setEvaluationDate(request.getEvaluationDate());
        performance.setRating(request.getRating());
        performance.setCompletedTasks(request.getCompletedTasks());
        performance.setAttendancePercentage(request.getAttendancePercentage());
        performance.setFeedback(request.getFeedback());
        performance.setEvaluatedBy(request.getEvaluatedBy());
        performance.setRemarks(request.getRemarks());

        VolunteerPerformance saved =
                repository.save(performance);

        return mapToResponse(saved);
    }

    @Override
    public VolunteerPerformanceResponse getPerformanceById(
            Long performanceId) {

        VolunteerPerformance performance =
                repository.findById(performanceId)
                        .orElseThrow(() ->
                                new RuntimeException("Performance Not Found"));

        return mapToResponse(performance);
    }

    @Override
    public List<VolunteerPerformanceResponse> getAllPerformance() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VolunteerPerformanceResponse> getByVolunteerId(
            Long volunteerId) {

        return repository.findByVolunteerId(volunteerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VolunteerPerformanceResponse updatePerformance(
            Long performanceId,
            VolunteerPerformanceRequest request) {

        VolunteerPerformance performance =
                repository.findById(performanceId)
                        .orElseThrow(() ->
                                new RuntimeException("Performance Not Found"));

        performance.setVolunteerId(request.getVolunteerId());
        performance.setEvaluationDate(request.getEvaluationDate());
        performance.setRating(request.getRating());
        performance.setCompletedTasks(request.getCompletedTasks());
        performance.setAttendancePercentage(request.getAttendancePercentage());
        performance.setFeedback(request.getFeedback());
        performance.setEvaluatedBy(request.getEvaluatedBy());
        performance.setRemarks(request.getRemarks());

        VolunteerPerformance updated =
                repository.save(performance);

        return mapToResponse(updated);
    }

    @Override
    public void deletePerformance(Long performanceId) {

        repository.deleteById(performanceId);
    }

    private VolunteerPerformanceResponse mapToResponse(
            VolunteerPerformance performance) {

        VolunteerPerformanceResponse response =
                new VolunteerPerformanceResponse();

        response.setPerformanceId(performance.getPerformanceId());
        response.setVolunteerId(performance.getVolunteerId());
        response.setEvaluationDate(performance.getEvaluationDate());
        response.setRating(performance.getRating());
        response.setCompletedTasks(performance.getCompletedTasks());
        response.setAttendancePercentage(performance.getAttendancePercentage());
        response.setFeedback(performance.getFeedback());
        response.setEvaluatedBy(performance.getEvaluatedBy());
        response.setRemarks(performance.getRemarks());
        response.setCreatedAt(performance.getCreatedAt());
        response.setUpdatedAt(performance.getUpdatedAt());

        return response;
    }
}