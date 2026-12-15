package com.devconnect.DevConnect.dto.project;

/**
 * Request DTO for partial update of a Project (PATCH /api/v1/projects/{id}).
 * Omitted fields remain unchanged. Explicit JSON null values also deserialize to null
 * and are ignored (left unchanged) rather than clearing existing fields.
 */
public class PatchProjectRequestDTO {

    private String name;
    private String description;
    private String status;
    private Long ownerId;

    public PatchProjectRequestDTO() {}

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
