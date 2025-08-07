package com.mindgate.main.dto;

public class CandidateDTO {
    private String candidateId;
    private String name;
    private String email;
    private String primarySkill;
    private String secondarySkill;
    private String tertiarySkill;
    private Integer experience;
    private String isInternal;
    private String status;
    private String resumeLink;
    private String jobRequestId;
    private String jobTitle;
    
    // Constructors
    public CandidateDTO() {}
    
    public CandidateDTO(String candidateId, String name, String email, String primarySkill,
                       String secondarySkill, String tertiarySkill, Integer experience,
                       String isInternal, String status, String resumeLink,
                       String jobRequestId, String jobTitle) {
        this.candidateId = candidateId;
        this.name = name;
        this.email = email;
        this.primarySkill = primarySkill;
        this.secondarySkill = secondarySkill;
        this.tertiarySkill = tertiarySkill;
        this.experience = experience;
        this.isInternal = isInternal;
        this.status = status;
        this.resumeLink = resumeLink;
        this.jobRequestId = jobRequestId;
        this.jobTitle = jobTitle;
    }
    
    // Getters and Setters
    public String getCandidateId() { return candidateId; }
    public void setCandidateId(String candidateId) { this.candidateId = candidateId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPrimarySkill() { return primarySkill; }
    public void setPrimarySkill(String primarySkill) { this.primarySkill = primarySkill; }
    
    public String getSecondarySkill() { return secondarySkill; }
    public void setSecondarySkill(String secondarySkill) { this.secondarySkill = secondarySkill; }
    
    public String getTertiarySkill() { return tertiarySkill; }
    public void setTertiarySkill(String tertiarySkill) { this.tertiarySkill = tertiarySkill; }
    
    public Integer getExperience() { return experience; }
    public void setExperience(Integer experience) { this.experience = experience; }
    
    public String getIsInternal() { return isInternal; }
    public void setIsInternal(String isInternal) { this.isInternal = isInternal; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getResumeLink() { return resumeLink; }
    public void setResumeLink(String resumeLink) { this.resumeLink = resumeLink; }
    
    public String getJobRequestId() { return jobRequestId; }
    public void setJobRequestId(String jobRequestId) { this.jobRequestId = jobRequestId; }
    
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
}