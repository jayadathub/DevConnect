package com.devconnect.DevConnect.dto.project;

/**
 * Request DTO for full update of a Project (PUT /api/v1/projects/{id}).
 * Replaces all client-editable fields; omitted/null optional fields (e.g. description)
 * overwrite existing values. Server-controlled fields (id, createdAt, updatedAt) are excluded.
 */
public class UpdateProjectRequestDTO {

    private String name;
    private String description;
    private String status;
    private Long ownerId;

    public UpdateProjectRequestDTO() {}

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
