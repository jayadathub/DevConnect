package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectMember;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getAllProjects() {
        return toResponseDTOList(projectRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public ProjectResponseDTO getProjectById(Long id) {
        Optional<Project> project = projectRepository.findById(id);
        if (project.isEmpty()) {
            return null;
        }
        return toResponseDTO(project.get());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return toResponseDTOList(projectRepository.findProjectsBySkill(skill));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id) {
        return toResponseDTOList(projectRepository.findProjectsByDeveloperId(id));
    }

    @Override
    public ProjectResponseDTO createProject(CreateProjectRequestDTO createProjectRequestDTO) {
        if (projectRepository.existsByNameAndOwnerDeveloperId(
                createProjectRequestDTO.getName(),
                createProjectRequestDTO.getOwnerId())) {
            return null;
        }

        Developer owner = resolveDeveloper(createProjectRequestDTO.getOwnerId());

        Project newProject = new Project();
        newProject.setName(createProjectRequestDTO.getName());
        newProject.setDescription(createProjectRequestDTO.getDescription());
        newProject.setStatus(createProjectRequestDTO.getStatus());
        newProject.setOwner(owner);

        Project savedProject = projectRepository.save(newProject);
        return toResponseDTO(savedProject);
    }

    @Override
    public ProjectResponseDTO replaceProject(Long id, UpdateProjectRequestDTO updateProjectRequestDTO) {
        Optional<Project> existingOpt = projectRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return null;
        }

        Developer owner = resolveDeveloper(updateProjectRequestDTO.getOwnerId());

        if (projectRepository.existsByNameAndOwnerDeveloperIdAndIdNot(
                updateProjectRequestDTO.getName(),
                owner.getDeveloperId(),
                id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Project with this name already exists for this owner");
        }

        Project existing = existingOpt.get();
        existing.setName(updateProjectRequestDTO.getName());
        existing.setDescription(updateProjectRequestDTO.getDescription());
        existing.setStatus(updateProjectRequestDTO.getStatus());
        existing.setOwner(owner);

        Project savedProject = projectRepository.save(existing);
        return toResponseDTO(savedProject);
    }

    @Override
    public ProjectResponseDTO updateProject(Long id, PatchProjectRequestDTO patchProjectRequestDTO) {
        Optional<Project> existingOpt = projectRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return null;
        }

        Project existing = existingOpt.get();
        String targetName = patchProjectRequestDTO.getName() != null
                ? patchProjectRequestDTO.getName()
                : existing.getName();
        Long targetOwnerId = patchProjectRequestDTO.getOwnerId() != null
                ? patchProjectRequestDTO.getOwnerId()
                : existing.getOwner().getDeveloperId();

        if ((patchProjectRequestDTO.getName() != null || patchProjectRequestDTO.getOwnerId() != null)
                && projectRepository.existsByNameAndOwnerDeveloperIdAndIdNot(targetName, targetOwnerId, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Project with this name already exists for this owner");
        }

        if (patchProjectRequestDTO.getName() != null) {
            existing.setName(patchProjectRequestDTO.getName());
        }
        if (patchProjectRequestDTO.getDescription() != null) {
            existing.setDescription(patchProjectRequestDTO.getDescription());
        }
        if (patchProjectRequestDTO.getStatus() != null) {
            existing.setStatus(patchProjectRequestDTO.getStatus());
        }
        if (patchProjectRequestDTO.getOwnerId() != null) {
            existing.setOwner(resolveDeveloper(patchProjectRequestDTO.getOwnerId()));
        }

        Project savedProject = projectRepository.save(existing);
        return toResponseDTO(savedProject);
    }

    private Developer resolveDeveloper(Long developerId) {
        if (developerId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Owner ID is required");
        }
        Optional<Developer> developer = developerRepository.findById(developerId);
        if (developer.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found with id: " + developerId);
        }
        return developer.get();
    }

    private List<ProjectResponseDTO> toResponseDTOList(List<Project> projects) {
        List<ProjectResponseDTO> responses = new ArrayList<>();
        for (Project project : projects) {
            responses.add(toResponseDTO(project));
        }
        return responses;
    }

    private ProjectResponseDTO toResponseDTO(Project project) {
        ProjectResponseDTO response = new ProjectResponseDTO();
        response.setId(project.getId());
        response.setName(project.getName());
        response.setDescription(project.getDescription());
        response.setStatus(project.getStatus());
        if (project.getOwner() != null) {
            response.setOwnerId(project.getOwner().getDeveloperId());
        }

        List<Long> memberDeveloperIds = new ArrayList<>();
        if (project.getMembers() != null) {
            for (ProjectMember member : project.getMembers()) {
                if (member.getDeveloper() != null) {
                    memberDeveloperIds.add(member.getDeveloper().getDeveloperId());
                }
            }
        }
        response.setMemberDeveloperIds(memberDeveloperIds);
        response.setCreatedAt(project.getCreatedAt());
        response.setUpdatedAt(project.getUpdatedAt());
        return response;
    }
}
