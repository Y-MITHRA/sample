package com.mindgate.main.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "documents")
public class Document {
    
    @Id
    @Column(name = "doc_id")
    private String docId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id")
    private Candidate candidate;
    
    @Column(name = "file_name", length = 255)
    private String fileName;
    
    @Column(name = "uploaded_at")
    private LocalDate uploadedAt;
    
    // Constructors
    public Document() {}
    
    public Document(String docId, Candidate candidate, String fileName, LocalDate uploadedAt) {
        this.docId = docId;
        this.candidate = candidate;
        this.fileName = fileName;
        this.uploadedAt = uploadedAt;
    }
    
    // Getters and Setters
    public String getDocId() { return docId; }
    public void setDocId(String docId) { this.docId = docId; }
    
    public Candidate getCandidate() { return candidate; }
    public void setCandidate(Candidate candidate) { this.candidate = candidate; }
    
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    
    public LocalDate getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDate uploadedAt) { this.uploadedAt = uploadedAt; }
}