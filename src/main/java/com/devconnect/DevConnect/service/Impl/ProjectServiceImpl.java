package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProjectServiceImpl implements ProjectService {

    // In-memory store mapping projectId -> Project (resets when server restarts)
    private final Map<Long, Project> projectStore = new ConcurrentHashMap<>();
    // Auto-incrementing ID generator safe for concurrent requests
    private final AtomicLong counter = new AtomicLong(1);

    // Return a list copy of all stored projects
    @Override
    public List<Project> getAllProjects() {
        return new ArrayList<>(projectStore.values());
    }

    // Fetch a single project by ID (returns null if not found)
    @Override
    public Project getProjectById(Long id) {
        return projectStore.get(id);
    }

    // Find all projects whose skills list includes the requested skill
    @Override
    public List<Project> getProjectsBySkill(String skill) {
        List<Project> projectsWithSkill = new ArrayList<>();
        for (Project project : projectStore.values()) {
            if (project.getSkills() != null && project.getSkills().contains(skill)) {
                projectsWithSkill.add(project);
            }
        }
        return projectsWithSkill;
    }

    // Find all projects where the developer is either the owner or a member
    @Override
    public List<Project> getProjectsByDeveloperId(Long id) {
        List<Project> developerProjects = new ArrayList<>();
        for (Project project : projectStore.values()) {
            if (id.equals(project.getOwnerId()) ||
                    (project.getMembers() != null && project.getMembers().contains(id))) {
                developerProjects.add(project);
            }
        }
        return developerProjects;
    }

    // Assign a new unique ID and save the project in the store
    @Override
    public Project createProject(Project project) {
        project.setProjectId(counter.getAndIncrement());
        projectStore.put(project.getProjectId(), project);
        return project;
    }

    // Full update (PUT): replace the project while preserving its original ID and createdAt
    @Override
    public Project replaceProject(Long id, Project project) {
        Project existing = projectStore.get(id);
        if (existing == null) {
            return null;
        }
        project.setProjectId(id);
        project.setCreatedAt(existing.getCreatedAt());
        projectStore.put(id, project);
        return project;
    }

    // Partial update (PATCH): update only the fields included in updatedValues
    @Override
    public Project updateProject(Long id, Map<String, Object> updatedValues) {
        Project existing = projectStore.get(id);
        if (existing == null) {
            return null;
        }
        if (updatedValues.containsKey("projectTitle")) {
            existing.setProjectTitle((String) updatedValues.get("projectTitle"));
        }
        if (updatedValues.containsKey("description")) {
            existing.setDescription((String) updatedValues.get("description"));
        }
        if (updatedValues.containsKey("githubUrl")) {
            existing.setGithubUrl((String) updatedValues.get("githubUrl"));
        }
        // JSON numbers arrive as Integer inside Map<String, Object>, so convert via Number
        if (updatedValues.containsKey("ownerId")) {
            existing.setOwnerId(((Number) updatedValues.get("ownerId")).longValue());
        }
        if (updatedValues.containsKey("skills")) {
            existing.setSkills((List<String>) updatedValues.get("skills"));
        }
        if (updatedValues.containsKey("members")) {
            List<Long> members = new ArrayList<>();
            for (Object member : (List<?>) updatedValues.get("members")) {
                members.add(((Number) member).longValue());
            }
            existing.setMembers(members);
        }
        return existing;
    }
}
