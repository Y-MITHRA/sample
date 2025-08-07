package com.mindgate.main.controller;

import com.mindgate.main.dto.JobRequestDTO;
import com.mindgate.main.service.JobRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/job-requests")
@CrossOrigin(origins = "http://localhost:4200")
public class JobRequestController {

    @Autowired
    private JobRequestService jobRequestService;

    @GetMapping("/titles")
    public ResponseEntity<List<String>> getAllJobTitles() {
        List<String> titles = jobRequestService.getAllApprovedJobTitles();
        return ResponseEntity.ok(titles);
    }

    @GetMapping("/by-title/{title}")
    public ResponseEntity<List<JobRequestDTO>> getJobRequestsByTitle(@PathVariable String title) {
        List<JobRequestDTO> jobRequests = jobRequestService.getJobRequestsByTitle(title);
        return ResponseEntity.ok(jobRequests);
    }

    @GetMapping("/{requestId}")
    public ResponseEntity<JobRequestDTO> getJobRequestById(@PathVariable String requestId) {
        JobRequestDTO jobRequest = jobRequestService.getJobRequestById(requestId);
        if (jobRequest != null) {
            return ResponseEntity.ok(jobRequest);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}