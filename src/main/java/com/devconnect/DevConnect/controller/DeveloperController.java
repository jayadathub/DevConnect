package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/developers")
@RestController
public class DeveloperController {

    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    @GetMapping
    public ResponseEntity<List<DeveloperResponseDTO>> getDevelopers() {
        List<DeveloperResponseDTO> allDevelopers = developerService.getAllDevelopers();

        if (allDevelopers == null || allDevelopers.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(allDevelopers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> getDeveloperById(@PathVariable Long id) {
        DeveloperResponseDTO developer = developerService.getDeveloperById(id);

        if (developer == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(developer);
    }

    @GetMapping("/search")
    public ResponseEntity<List<DeveloperResponseDTO>> getDeveloperBySkill(
            @RequestParam String skill,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "10") int count) {

        List<DeveloperResponseDTO> developers = developerService.getDevelopersBySkill(skill);

        if (developers == null || developers.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(developers);
    }

    @PostMapping
    public ResponseEntity<DeveloperResponseDTO> createDeveloper(
            @RequestBody CreateDeveloperRequestDTO createDeveloperRequestDTO) {

        DeveloperResponseDTO response = developerService.createDeveloper(createDeveloperRequestDTO);

        if (response == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> replaceDeveloper(
            @PathVariable Long id,
            @RequestBody UpdateDeveloperRequestDTO updateDeveloperRequestDTO) {

        DeveloperResponseDTO updatedDeveloper = developerService.replaceDeveloper(id, updateDeveloperRequestDTO);

        if (updatedDeveloper == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(updatedDeveloper);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> updateDeveloper(
            @PathVariable Long id,
            @RequestBody PatchDeveloperRequestDTO patchDeveloperRequestDTO) {

        DeveloperResponseDTO updatedDeveloper = developerService.updateDeveloper(id, patchDeveloperRequestDTO);

        if (updatedDeveloper == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(updatedDeveloper);
    }
}
