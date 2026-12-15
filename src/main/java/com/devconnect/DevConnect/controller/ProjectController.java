package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequestDTO;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public ResponseEntity<List<ProjectResponseDTO>> getAllProjects() {
        List<ProjectResponseDTO> projects = projectService.getAllProjects();

        if (projects == null || projects.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(projects);
    }

    // GET /api/v1/projects/{id} -> fetch one project by ID, or 404 if missing
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> getProjectById(@PathVariable Long id) {
        ProjectResponseDTO project = projectService.getProjectById(id);

        if (project == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(project);
    }

    // GET /api/v1/projects/search?skill=... -> filter projects by skill, or 404 if none match
    @GetMapping("/search")
    public ResponseEntity<List<ProjectResponseDTO>> getProjectsBySkill(@RequestParam String skill) {
        List<ProjectResponseDTO> projects = projectService.getProjectsBySkill(skill);

        if (projects == null || projects.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(projects);
    }

    // GET /api/v1/projects/developers/{id} -> fetch projects owned by or including a developer
    @GetMapping("/developers/{id}")
    public ResponseEntity<List<ProjectResponseDTO>> getProjectsByDeveloperId(@PathVariable Long id) {
        List<ProjectResponseDTO> projects = projectService.getProjectsByDeveloperId(id);

        if (projects == null || projects.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(projects);
    }

    // POST /api/v1/projects -> create a new project (201 Created), or 409 Conflict if rejected
    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createProject(
            @RequestBody CreateProjectRequestDTO createProjectRequestDTO) {
        ProjectResponseDTO newProject = projectService.createProject(createProjectRequestDTO);

        if (newProject == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(newProject);
    }

    // PUT /api/v1/projects/{id} -> replace an entire project, or 404 if missing
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> replaceProject(
            @PathVariable Long id,
            @RequestBody UpdateProjectRequestDTO updateProjectRequestDTO) {
        ProjectResponseDTO updatedProject = projectService.replaceProject(id, updateProjectRequestDTO);

        if (updatedProject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().body(updatedProject);
    }

    // PATCH /api/v1/projects/{id} -> partially update selected project fields, or 404 if missing
    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> updateProject(
            @PathVariable Long id,
            @RequestBody PatchProjectRequestDTO patchProjectRequestDTO) {
        ProjectResponseDTO updatedProject = projectService.updateProject(id, patchProjectRequestDTO);

        if (updatedProject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().body(updatedProject);
    }
}
