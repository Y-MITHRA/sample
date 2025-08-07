package com.mindgate.main.controller;

import com.mindgate.main.dto.CandidateDTO;
import com.mindgate.main.dto.UpdateCandidateStatusRequest;
import com.mindgate.main.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidates")
@CrossOrigin(origins = "http://localhost:4200")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @GetMapping("/job-request/{jobRequestId}")
    public ResponseEntity<List<CandidateDTO>> getCandidatesByJobRequest(
            @PathVariable String jobRequestId) {
        List<CandidateDTO> candidates = candidateService.getCandidatesByJobRequestId(jobRequestId);
        return ResponseEntity.ok(candidates);
    }

    @GetMapping("/job-request/{jobRequestId}/filtered")
    public ResponseEntity<List<CandidateDTO>> getFilteredCandidates(
            @PathVariable String jobRequestId,
            @RequestParam(defaultValue = "false") boolean skillsMatched) {
        List<CandidateDTO> candidates = candidateService.getFilteredCandidates(jobRequestId, skillsMatched);
        return ResponseEntity.ok(candidates);
    }

    @PutMapping("/status")
    public ResponseEntity<String> updateCandidateStatus(
            @RequestBody UpdateCandidateStatusRequest request) {
        try {
            candidateService.updateCandidateStatus(request.getCandidateIds(), request.getStatus());
            return ResponseEntity.ok("Candidate status updated successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating candidate status: " + e.getMessage());
        }
    }
}