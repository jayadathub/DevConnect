package com.devconnect.DevConnect.dto.project;

/**
 * Request DTO for creating a new Project (POST /api/v1/projects).
 * Represents owner via ownerId rather than a nested Developer entity.
 * Excludes server-controlled fields (id, createdAt, updatedAt).
 */
public class CreateProjectRequestDTO {

    private String name;
    private String description;
    private String status;
    private Long ownerId;

    public CreateProjectRequestDTO() {}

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
}
