package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return List.of();
    }

    @Override
    public DeveloperResponseDTO getDeveloperById(Long developerId) {
        return null;
    }

    @Override
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return List.of();
    }

    @Override
    public DeveloperResponseDTO createDeveloper(CreateDeveloperRequestDTO createDeveloperRequestDTO) {
        return null;
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long developerId, UpdateDeveloperRequestDTO updateDeveloperRequestDTO) {
        return null;
    }

    @Override
    public DeveloperResponseDTO updateDeveloper(Long developerId, PatchDeveloperRequestDTO patchDeveloperRequestDTO) {
        return null;
    }

}
