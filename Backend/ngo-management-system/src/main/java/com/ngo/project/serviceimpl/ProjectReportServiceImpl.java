package com.ngo.project.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.project.entity.ProjectMaster;
import com.ngo.project.entity.ProjectReport;
import com.ngo.project.repository.ProjectRepository;
import com.ngo.project.repository.ProjectReportRepository;
import com.ngo.project.service.ProjectReportService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectReportServiceImpl implements ProjectReportService {

    private final ProjectReportRepository reportRepository;
    private final ProjectRepository projectRepository;

    @Override
    public ProjectReport save(ProjectReport report) {

        ProjectMaster project = projectRepository.findById(
                report.getProject().getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        report.setProject(project);

        return reportRepository.save(report);
    }

    @Override
    public ProjectReport update(Long id, ProjectReport report) {

        ProjectReport existing = reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found"));

        ProjectMaster project = projectRepository.findById(
                report.getProject().getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        existing.setProject(project);
        existing.setReportTitle(report.getReportTitle());
        existing.setReportType(report.getReportType());
        existing.setReportFromDate(report.getReportFromDate());
        existing.setReportToDate(report.getReportToDate());
        existing.setGeneratedBy(report.getGeneratedBy());
        existing.setGeneratedDate(report.getGeneratedDate());
        existing.setFilePath(report.getFilePath());
        existing.setRemarks(report.getRemarks());
        existing.setStatus(report.getStatus());

        return reportRepository.save(existing);
    }

    @Override
    public ProjectReport getById(Long id) {

        return reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found"));
    }

    @Override
    public List<ProjectReport> getAll() {

        return reportRepository.findAll();
    }

    @Override
    public List<ProjectReport> getByProject(Long projectId) {

        return reportRepository.findByProjectProjectId(projectId);
    }

    @Override
    public void delete(Long id) {

        ProjectReport report = getById(id);
        reportRepository.delete(report);
    }
}