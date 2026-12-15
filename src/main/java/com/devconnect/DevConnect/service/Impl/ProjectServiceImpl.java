package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequestDTO;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        return List.of();
    }

    @Override
    public ProjectResponseDTO getProjectById(Long id) {
        return null;
    }

    @Override
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return List.of();
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id) {
        return List.of();
    }

    @Override
    public ProjectResponseDTO createProject(CreateProjectRequestDTO createProjectRequestDTO) {
        return null;
    }

    @Override
    public ProjectResponseDTO replaceProject(Long id, UpdateProjectRequestDTO updateProjectRequestDTO) {
        return null;
    }

    @Override
    public ProjectResponseDTO updateProject(Long id, PatchProjectRequestDTO patchProjectRequestDTO) {
        return null;
    }
}
