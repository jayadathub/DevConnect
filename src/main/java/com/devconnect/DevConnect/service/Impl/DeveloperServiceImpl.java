package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return toResponseDTOList(developerRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public DeveloperResponseDTO getDeveloperById(Long developerId) {
        Optional<Developer> developer = developerRepository.findById(developerId);
        if (developer.isEmpty()) {
            return null;
        }
        return toResponseDTO(developer.get());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return toResponseDTOList(developerRepository.getDeveloperBySkill(skill));
    }

    @Override
    public DeveloperResponseDTO createDeveloper(CreateDeveloperRequestDTO createDeveloperRequestDTO) {
        if (developerRepository.existsByEmailOrPhoneNumber(
                createDeveloperRequestDTO.getEmail(),
                createDeveloperRequestDTO.getPhoneNumber())) {
            return null;
        }

        Developer newDeveloper = new Developer();
        newDeveloper.setName(createDeveloperRequestDTO.getName());
        newDeveloper.setEmail(createDeveloperRequestDTO.getEmail());
        newDeveloper.setPhoneNumber(createDeveloperRequestDTO.getPhoneNumber());
        newDeveloper.setBio(createDeveloperRequestDTO.getBio());
        newDeveloper.setLinkedInURL(createDeveloperRequestDTO.getLinkedInUrl());
        newDeveloper.setGitHubURL(createDeveloperRequestDTO.getGithubUrl());
        if (createDeveloperRequestDTO.getSkills() != null) {
            newDeveloper.setSkills(new ArrayList<>(createDeveloperRequestDTO.getSkills()));
        } else {
            newDeveloper.setSkills(new ArrayList<>());
        }

        Developer savedDeveloper = developerRepository.save(newDeveloper);
        return toResponseDTO(savedDeveloper);
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long developerId, UpdateDeveloperRequestDTO updateDeveloperRequestDTO) {
        Optional<Developer> existingOpt = developerRepository.findById(developerId);
        if (existingOpt.isEmpty()) {
            return null;
        }

        if (developerRepository.existsByEmailAndDeveloperIdNot(updateDeveloperRequestDTO.getEmail(), developerId)
                || developerRepository.existsByPhoneNumberAndDeveloperIdNot(updateDeveloperRequestDTO.getPhoneNumber(), developerId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email or phone number already exists");
        }

        Developer existing = existingOpt.get();
        existing.setName(updateDeveloperRequestDTO.getName());
        existing.setEmail(updateDeveloperRequestDTO.getEmail());
        existing.setPhoneNumber(updateDeveloperRequestDTO.getPhoneNumber());
        existing.setBio(updateDeveloperRequestDTO.getBio());
        existing.setLinkedInURL(updateDeveloperRequestDTO.getLinkedInUrl());
        existing.setGitHubURL(updateDeveloperRequestDTO.getGithubUrl());
        if (updateDeveloperRequestDTO.getSkills() != null) {
            existing.setSkills(new ArrayList<>(updateDeveloperRequestDTO.getSkills()));
        } else {
            existing.setSkills(new ArrayList<>());
        }

        Developer savedDeveloper = developerRepository.save(existing);
        return toResponseDTO(savedDeveloper);
    }

    @Override
    public DeveloperResponseDTO updateDeveloper(Long developerId, PatchDeveloperRequestDTO patchDeveloperRequestDTO) {
        Optional<Developer> existingOpt = developerRepository.findById(developerId);
        if (existingOpt.isEmpty()) {
            return null;
        }

        if (patchDeveloperRequestDTO.getEmail() != null
                && developerRepository.existsByEmailAndDeveloperIdNot(patchDeveloperRequestDTO.getEmail(), developerId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        if (patchDeveloperRequestDTO.getPhoneNumber() != null
                && developerRepository.existsByPhoneNumberAndDeveloperIdNot(patchDeveloperRequestDTO.getPhoneNumber(), developerId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
        }

        Developer existing = existingOpt.get();
        if (patchDeveloperRequestDTO.getName() != null) {
            existing.setName(patchDeveloperRequestDTO.getName());
        }
        if (patchDeveloperRequestDTO.getEmail() != null) {
            existing.setEmail(patchDeveloperRequestDTO.getEmail());
        }
        if (patchDeveloperRequestDTO.getPhoneNumber() != null) {
            existing.setPhoneNumber(patchDeveloperRequestDTO.getPhoneNumber());
        }
        if (patchDeveloperRequestDTO.getBio() != null) {
            existing.setBio(patchDeveloperRequestDTO.getBio());
        }
        if (patchDeveloperRequestDTO.getLinkedInUrl() != null) {
            existing.setLinkedInURL(patchDeveloperRequestDTO.getLinkedInUrl());
        }
        if (patchDeveloperRequestDTO.getGithubUrl() != null) {
            existing.setGitHubURL(patchDeveloperRequestDTO.getGithubUrl());
        }
        if (patchDeveloperRequestDTO.getSkills() != null) {
            existing.setSkills(new ArrayList<>(patchDeveloperRequestDTO.getSkills()));
        }

        Developer savedDeveloper = developerRepository.save(existing);
        return toResponseDTO(savedDeveloper);
    }

    private List<DeveloperResponseDTO> toResponseDTOList(List<Developer> developers) {
        List<DeveloperResponseDTO> responses = new ArrayList<>();
        for (Developer developer : developers) {
            responses.add(toResponseDTO(developer));
        }
        return responses;
    }

    private DeveloperResponseDTO toResponseDTO(Developer developer) {
        DeveloperResponseDTO response = new DeveloperResponseDTO();
        response.setId(developer.getDeveloperId());
        response.setName(developer.getName());
        response.setEmail(developer.getEmail());
        response.setPhoneNumber(developer.getPhoneNumber());
        response.setBio(developer.getBio());
        response.setLinkedInUrl(developer.getLinkedInURL());
        response.setGithubUrl(developer.getGitHubURL());
        if (developer.getSkills() != null) {
            response.setSkills(new ArrayList<>(developer.getSkills()));
        } else {
            response.setSkills(new ArrayList<>());
        }
        response.setCreatedAt(developer.getCreatedAt());
        response.setUpdatedAt(developer.getUpdatedAt());
        return response;
    }
}
