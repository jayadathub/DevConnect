package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    // Constructor injection of the ProjectService bean
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // GET /api/v1/projects -> fetch all projects, or 404 if none exist
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        List<Project> projects = projectService.getAllProjects();

        if (projects == null || projects.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(projects);
    }

    // GET /api/v1/projects/{id} -> fetch one project by ID, or 404 if missing
    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);

        if (project == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(project);
    }

    // GET /api/v1/projects/search?skill=... -> filter projects by skill, or 404 if none match
    @GetMapping("/search")
    public ResponseEntity<List<Project>> getProjectsBySkill(@RequestParam String skill) {
        List<Project> projects = projectService.getProjectsBySkill(skill);

        if (projects == null || projects.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(projects);
    }

    // GET /api/v1/projects/developers/{id} -> fetch projects owned by or including a developer
    @GetMapping("/developers/{id}")
    public ResponseEntity<List<Project>> getProjectsByDeveloperId(@PathVariable Long id) {
        List<Project> projects = projectService.getProjectsByDeveloperId(id);

        if (projects == null || projects.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(projects);
    }

    // POST /api/v1/projects -> create a new project (201 Created), or 409 Conflict if rejected
    @PostMapping
    public ResponseEntity<Project> createProject(@RequestBody Project project) {
        Project newProject = projectService.createProject(project);

        if (newProject == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(newProject);
    }

    // PUT /api/v1/projects/{id} -> replace an entire project, or 404 if missing
    @PutMapping("/{id}")
    public ResponseEntity<Project> replaceProject(@PathVariable Long id, @RequestBody Project project) {
        Project updatedProject = projectService.replaceProject(id, project);

        if (updatedProject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().body(updatedProject);
    }

    // PATCH /api/v1/projects/{id} -> partially update selected project fields, or 404 if missing
    @PatchMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id,
                                                 @RequestBody Map<String, Object> updatedValues) {
        Project updatedProject = projectService.updateProject(id, updatedValues);

        if (updatedProject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().body(updatedProject);
    }
}
