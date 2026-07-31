package com.ngo.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.project.entity.ProjectTeam;
import com.ngo.project.service.ProjectTeamService;

@RestController
@RequestMapping("/api/project-team")
@CrossOrigin(origins = "*")
public class ProjectTeamController {

    private final ProjectTeamService teamService;

    public ProjectTeamController(ProjectTeamService teamService) {
        this.teamService = teamService;
    }

    @PostMapping
    public ResponseEntity<ProjectTeam> save(@RequestBody ProjectTeam team) {
        return new ResponseEntity<>(teamService.save(team), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProjectTeam>> getAll() {
        return ResponseEntity.ok(teamService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectTeam> getById(@PathVariable Long id) {
        return ResponseEntity.ok(teamService.getById(id));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<ProjectTeam>> getByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(teamService.getByProject(projectId));
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<ProjectTeam>> getByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(teamService.getByMember(memberId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectTeam> update(@PathVariable Long id,
                                              @RequestBody ProjectTeam team) {

        return ResponseEntity.ok(teamService.update(id, team));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        teamService.delete(id);

        return ResponseEntity.ok("Project Team assignment deleted successfully.");
    }

}