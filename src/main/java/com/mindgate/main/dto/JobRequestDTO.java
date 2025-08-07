package com.mindgate.main.dto;

import java.time.LocalDate;

public class JobRequestDTO {
    private String requestId;
    private String projectId;
    private String projectName;
    private String title;
    private String primarySkillRequired;
    private String secondarySkillRequired;
    private String tertiarySkillRequired;
    private Integer experience;
    private Integer numberOfOpenings;
    private String createdBy;
    private LocalDate createdDate;
    private String status;
    private String roleRequested;
    private String assignedToPm;
    
    // Constructors
    public JobRequestDTO() {}
    
    public JobRequestDTO(String requestId, String projectId, String projectName, String title,
                        String primarySkillRequired, String secondarySkillRequired,
                        String tertiarySkillRequired, Integer experience, Integer numberOfOpenings,
                        String createdBy, LocalDate createdDate, String status,
                        String roleRequested, String assignedToPm) {
        this.requestId = requestId;
        this.projectId = projectId;
        this.projectName = projectName;
        this.title = title;
        this.primarySkillRequired = primarySkillRequired;
        this.secondarySkillRequired = secondarySkillRequired;
        this.tertiarySkillRequired = tertiarySkillRequired;
        this.experience = experience;
        this.numberOfOpenings = numberOfOpenings;
        this.createdBy = createdBy;
        this.createdDate = createdDate;
        this.status = status;
        this.roleRequested = roleRequested;
        this.assignedToPm = assignedToPm;
    }
    
    // Getters and Setters
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }
    
    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }
    
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getPrimarySkillRequired() { return primarySkillRequired; }
    public void setPrimarySkillRequired(String primarySkillRequired) { this.primarySkillRequired = primarySkillRequired; }
    
    public String getSecondarySkillRequired() { return secondarySkillRequired; }
    public void setSecondarySkillRequired(String secondarySkillRequired) { this.secondarySkillRequired = secondarySkillRequired; }
    
    public String getTertiarySkillRequired() { return tertiarySkillRequired; }
    public void setTertiarySkillRequired(String tertiarySkillRequired) { this.tertiarySkillRequired = tertiarySkillRequired; }
    
    public Integer getExperience() { return experience; }
    public void setExperience(Integer experience) { this.experience = experience; }
    
    public Integer getNumberOfOpenings() { return numberOfOpenings; }
    public void setNumberOfOpenings(Integer numberOfOpenings) { this.numberOfOpenings = numberOfOpenings; }
    
    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getRoleRequested() { return roleRequested; }
    public void setRoleRequested(String roleRequested) { this.roleRequested = roleRequested; }
    
    public String getAssignedToPm() { return assignedToPm; }
    public void setAssignedToPm(String assignedToPm) { this.assignedToPm = assignedToPm; }
}