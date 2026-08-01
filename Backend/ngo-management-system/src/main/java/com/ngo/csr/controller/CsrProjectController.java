package com.ngo.csr.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.csr.entity.CsrProject;
import com.ngo.csr.service.CsrProjectService;

@RestController
@RequestMapping("/api/csr/projects")
@CrossOrigin("*")
public class CsrProjectController {

    private final CsrProjectService service;

    public CsrProjectController(CsrProjectService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CsrProject> createProject(@RequestBody CsrProject project) {
        return new ResponseEntity<>(service.createProject(project), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CsrProject>> getAllProjects() {
        return ResponseEntity.ok(service.getAllProjects());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CsrProject> getProjectById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getProjectById(id));
    }

    @GetMapping("/partner/{partnerId}")
    public ResponseEntity<List<CsrProject>> getProjectsByPartnerId(@PathVariable Long partnerId) {
        return ResponseEntity.ok(service.getProjectsByPartnerId(partnerId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CsrProject> updateProject(@PathVariable Long id, @RequestBody CsrProject project) {
        return ResponseEntity.ok(service.updateProject(id, project));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(@PathVariable Long id) {
        service.deleteProject(id);
        return ResponseEntity.ok("CSR Project deleted successfully.");
    }
}
