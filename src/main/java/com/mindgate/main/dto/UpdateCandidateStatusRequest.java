package com.mindgate.main.dto;

import java.util.List;

public class UpdateCandidateStatusRequest {
    private List<String> candidateIds;
    private String status;
    
    // Constructors
    public UpdateCandidateStatusRequest() {}
    
    public UpdateCandidateStatusRequest(List<String> candidateIds, String status) {
        this.candidateIds = candidateIds;
        this.status = status;
    }
    
    // Getters and Setters
    public List<String> getCandidateIds() { return candidateIds; }
    public void setCandidateIds(List<String> candidateIds) { this.candidateIds = candidateIds; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}