package com.mindgate.main.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "candidates")
public class Candidate {
    
    @Id
    @Column(name = "candidate_id")
    private String candidateId;
    
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;
    
    @Column(name = "password", nullable = false, length = 100)
    private String password;
    
    @Column(name = "primary_skill", nullable = false, length = 50)
    private String primarySkill;
    
    @Column(name = "secondary_skill", length = 50)
    private String secondarySkill;
    
    @Column(name = "tertiary_skill", length = 50)
    private String tertiarySkill;
    
    @Column(name = "experience")
    private Integer experience;
    
    @Column(name = "is_internal", length = 5)
    private String isInternal;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_request_id")
    private JobRequest jobRequest;
    
    @Column(name = "status", length = 20)
    private String status;
    
    @Column(name = "resume_link", length = 255)
    private String resumeLink;
    
    @OneToMany(mappedBy = "candidate", fetch = FetchType.LAZY)
    private List<Interview> interviews;
    
    @OneToMany(mappedBy = "candidate", fetch = FetchType.LAZY)
    private List<Document> documents;
    
    // Constructors
    public Candidate() {}
    
    public Candidate(String candidateId, String name, String email, String password,
                    String primarySkill, String secondarySkill, String tertiarySkill,
                    Integer experience, String isInternal, Employee employee,
                    JobRequest jobRequest, String status, String resumeLink) {
        this.candidateId = candidateId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.primarySkill = primarySkill;
        this.secondarySkill = secondarySkill;
        this.tertiarySkill = tertiarySkill;
        this.experience = experience;
        this.isInternal = isInternal;
        this.employee = employee;
        this.jobRequest = jobRequest;
        this.status = status;
        this.resumeLink = resumeLink;
    }
    
    // Getters and Setters
    public String getCandidateId() { return candidateId; }
    public void setCandidateId(String candidateId) { this.candidateId = candidateId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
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
    
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    
    public JobRequest getJobRequest() { return jobRequest; }
    public void setJobRequest(JobRequest jobRequest) { this.jobRequest = jobRequest; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getResumeLink() { return resumeLink; }
    public void setResumeLink(String resumeLink) { this.resumeLink = resumeLink; }
    
    public List<Interview> getInterviews() { return interviews; }
    public void setInterviews(List<Interview> interviews) { this.interviews = interviews; }
    
    public List<Document> getDocuments() { return documents; }
    public void setDocuments(List<Document> documents) { this.documents = documents; }
}