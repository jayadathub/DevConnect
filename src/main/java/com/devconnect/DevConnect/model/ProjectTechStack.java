package com.devconnect.DevConnect.model;

import jakarta.persistence.*;

@Entity
@Table(name = "project_tech_stack")
public class ProjectTechStack {

    @EmbeddedId
    private ProjectTechStackKey id;

    @ManyToOne
    @MapsId("projectId")
    @JoinColumn(name = "project_id", nullable = false, foreignKey = @ForeignKey(name = "project_tech_stack_project_fk"))
    private Project project;

    @ManyToOne
    @MapsId("skillId")
    @JoinColumn(name = "skill_id", nullable = false, foreignKey = @ForeignKey(name = "project_tech_stack_skill_fk"))
    private Skill skill;

    public ProjectTechStack() {} // No arg constructor --> Required by Spring JPA

    public ProjectTechStackKey getId() {
        return id;
    }

    public void setId(ProjectTechStackKey id) {
        this.id = id;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }
}
