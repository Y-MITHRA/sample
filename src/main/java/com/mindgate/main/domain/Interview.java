package com.mindgate.main.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "interviews")
public class Interview {
    
    @Id
    @Column(name = "interview_id")
    private String interviewId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id")
    private Candidate candidate;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interviewer_id")
    private Employee interviewer;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_request_id")
    private JobRequest jobRequest;
    
    @Column(name = "interview_date", nullable = false)
    private LocalDate interviewDate;
    
    @Column(name = "result", length = 20)
    private String result;
    
    @Column(name = "status", length = 20)
    private String status;
    
    @Column(name = "remarks", length = 255)
    private String remarks;
    
    @OneToMany(mappedBy = "interview", fetch = FetchType.LAZY)
    private List<Assessment> assessments;
    
    // Constructors
    public Interview() {}
    
    public Interview(String interviewId, Candidate candidate, Employee interviewer,
                    JobRequest jobRequest, LocalDate interviewDate, String result,
                    String status, String remarks) {
        this.interviewId = interviewId;
        this.candidate = candidate;
        this.interviewer = interviewer;
        this.jobRequest = jobRequest;
        this.interviewDate = interviewDate;
        this.result = result;
        this.status = status;
        this.remarks = remarks;
    }
    
    // Getters and Setters
    public String getInterviewId() { return interviewId; }
    public void setInterviewId(String interviewId) { this.interviewId = interviewId; }
    
    public Candidate getCandidate() { return candidate; }
    public void setCandidate(Candidate candidate) { this.candidate = candidate; }
    
    public Employee getInterviewer() { return interviewer; }
    public void setInterviewer(Employee interviewer) { this.interviewer = interviewer; }
    
    public JobRequest getJobRequest() { return jobRequest; }
    public void setJobRequest(JobRequest jobRequest) { this.jobRequest = jobRequest; }
    
    public LocalDate getInterviewDate() { return interviewDate; }
    public void setInterviewDate(LocalDate interviewDate) { this.interviewDate = interviewDate; }
    
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    
    public List<Assessment> getAssessments() { return assessments; }
    public void setAssessments(List<Assessment> assessments) { this.assessments = assessments; }
}