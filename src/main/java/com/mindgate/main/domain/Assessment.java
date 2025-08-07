package com.mindgate.main.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "assessments")
public class Assessment {
    
    @Id
    @Column(name = "assessment_id")
    private String assessmentId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interview_id")
    private Interview interview;
    
    @Column(name = "technical_score")
    private Double technicalScore;
    
    @Column(name = "communication_score")
    private Double communicationScore;
    
    @Column(name = "result", length = 20)
    private String result;
    
    @Column(name = "comments", length = 255)
    private String comments;
    
    @Column(name = "assessed_at")
    private LocalDate assessedAt;
    
    // Constructors
    public Assessment() {}
    
    public Assessment(String assessmentId, Interview interview, Double technicalScore,
                     Double communicationScore, String result, String comments,
                     LocalDate assessedAt) {
        this.assessmentId = assessmentId;
        this.interview = interview;
        this.technicalScore = technicalScore;
        this.communicationScore = communicationScore;
        this.result = result;
        this.comments = comments;
        this.assessedAt = assessedAt;
    }
    
    // Getters and Setters
    public String getAssessmentId() { return assessmentId; }
    public void setAssessmentId(String assessmentId) { this.assessmentId = assessmentId; }
    
    public Interview getInterview() { return interview; }
    public void setInterview(Interview interview) { this.interview = interview; }
    
    public Double getTechnicalScore() { return technicalScore; }
    public void setTechnicalScore(Double technicalScore) { this.technicalScore = technicalScore; }
    
    public Double getCommunicationScore() { return communicationScore; }
    public void setCommunicationScore(Double communicationScore) { this.communicationScore = communicationScore; }
    
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    
    public LocalDate getAssessedAt() { return assessedAt; }
    public void setAssessedAt(LocalDate assessedAt) { this.assessedAt = assessedAt; }
}