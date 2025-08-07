package com.mindgate.main.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "job_requests")
public class JobRequest {
    
    @Id
    @Column(name = "request_id")
    private String requestId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;
    
    @Column(name = "title", nullable = false, length = 100)
    private String title;
    
    @Column(name = "primary_skill_required", nullable = false, length = 50)
    private String primarySkillRequired;
    
    @Column(name = "secondary_skill_required", length = 50)
    private String secondarySkillRequired;
    
    @Column(name = "tertiary_skill_required", length = 50)
    private String tertiarySkillRequired;
    
    @Column(name = "experience", nullable = false)
    private Integer experience;
    
    @Column(name = "number_of_openings", nullable = false)
    private Integer numberOfOpenings;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private Employee createdBy;
    
    @Column(name = "created_date")
    private LocalDate createdDate;
    
    @Column(name = "status", length = 20)
    private String status = "Pending";
    
    @Column(name = "role_requested", length = 50)
    private String roleRequested;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to_pm")
    private Employee assignedToPm;
    
    @OneToMany(mappedBy = "jobRequest", fetch = FetchType.LAZY)
    private List<Candidate> candidates;
    
    @OneToMany(mappedBy = "jobRequest", fetch = FetchType.LAZY)
    private List<Interview> interviews;
    
    // Constructors
    public JobRequest() {}
    
    public JobRequest(String requestId, Project project, String title, 
                     String primarySkillRequired, String secondarySkillRequired, 
                     String tertiarySkillRequired, Integer experience, 
                     Integer numberOfOpenings, Employee createdBy, 
                     LocalDate createdDate, String status, String roleRequested, 
                     Employee assignedToPm) {
        this.requestId = requestId;
        this.project = project;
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
    
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    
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
    
    public Employee getCreatedBy() { return createdBy; }
    public void setCreatedBy(Employee createdBy) { this.createdBy = createdBy; }
    
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getRoleRequested() { return roleRequested; }
    public void setRoleRequested(String roleRequested) { this.roleRequested = roleRequested; }
    
    public Employee getAssignedToPm() { return assignedToPm; }
    public void setAssignedToPm(Employee assignedToPm) { this.assignedToPm = assignedToPm; }
    
    public List<Candidate> getCandidates() { return candidates; }
    public void setCandidates(List<Candidate> candidates) { this.candidates = candidates; }
    
    public List<Interview> getInterviews() { return interviews; }
    public void setInterviews(List<Interview> interviews) { this.interviews = interviews; }
}