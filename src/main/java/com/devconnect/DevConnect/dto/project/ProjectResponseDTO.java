package com.devconnect.DevConnect.dto.project;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Response DTO for returning Project data without exposing JPA entity graphs.
 * Represents owner via ownerId and project members via memberDeveloperIds.
 */
public class ProjectResponseDTO {

    private Long id;
    private String name;
    private String description;
    private String status;
    private Long ownerId;
    private List<Long> memberDeveloperIds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ProjectResponseDTO() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public List<Long> getMemberDeveloperIds() {
        return memberDeveloperIds;
    }

    public void setMemberDeveloperIds(List<Long> memberDeveloperIds) {
        this.memberDeveloperIds = memberDeveloperIds;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
