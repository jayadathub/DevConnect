package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectMember;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProjectServiceImpl implements ProjectService {

    // In-memory store mapping id -> Project (resets when server restarts)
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

    // Skill filtering will be backed by ProjectTechStack once JPA repositories are added
    @Override
    public List<Project> getProjectsBySkill(String skill) {
        return new ArrayList<>();
    }

    // Find all projects where the developer is either the owner or a member
    @Override
    public List<Project> getProjectsByDeveloperId(Long id) {
        List<Project> developerProjects = new ArrayList<>();
        for (Project project : projectStore.values()) {
            if (project.getOwner() != null && id.equals(project.getOwner().getDeveloperId())) {
                developerProjects.add(project);
                continue;
            }
            if (project.getMembers() != null) {
                for (ProjectMember member : project.getMembers()) {
                    if (member.getDeveloper() != null && id.equals(member.getDeveloper().getDeveloperId())) {
                        developerProjects.add(project);
                        break;
                    }
                }
            }
        }
        return developerProjects;
    }

    // Assign a new unique ID and save the project in the store
    @Override
    public Project createProject(Project project) {
        project.setId(counter.getAndIncrement());
        projectStore.put(project.getId(), project);
        return project;
    }

    // Full update (PUT): replace the project while preserving its original ID and createdAt
    @Override
    public Project replaceProject(Long id, Project project) {
        Project existing = projectStore.get(id);
        if (existing == null) {
            return null;
        }
        project.setId(id);
        project.setCreatedAt(existing.getCreatedAt());
        projectStore.put(id, project);
        return project;
    }

    @Override
    public Project updateProject(Long id, Map<String, Object> updatedValues) {
        return null;
    }
}
