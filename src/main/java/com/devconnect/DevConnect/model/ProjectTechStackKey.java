package com.devconnect.DevConnect.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ProjectTechStackKey implements Serializable {

    @Column(name = "project_id")
    private Long projectId;

    @Column(name = "skill_id")
    private Long skillId;

    public ProjectTechStackKey() {} // No arg constructor --> Required by Spring JPA

    public ProjectTechStackKey(Long projectId, Long skillId) {
        this.projectId = projectId;
        this.skillId = skillId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProjectTechStackKey that)) return false;
        return Objects.equals(projectId, that.projectId) && Objects.equals(skillId, that.skillId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectId, skillId);
    }
}
