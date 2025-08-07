package com.mindgate.main.service;

import com.mindgate.main.domain.JobRequest;
import com.mindgate.main.dto.JobRequestDTO;
import com.mindgate.main.repository.JobRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class JobRequestService {

    @Autowired
    private JobRequestRepository jobRequestRepository;

    public List<String> getAllApprovedJobTitles() {
        return jobRequestRepository.findAllApprovedJobTitles();
    }

    public List<JobRequestDTO> getJobRequestsByTitle(String title) {
        List<JobRequest> jobRequests = jobRequestRepository.findByTitleAndStatusApproved(title);
        return jobRequests.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public JobRequestDTO getJobRequestById(String requestId) {
        Optional<JobRequest> jobRequestOpt = jobRequestRepository.findById(requestId);
        return jobRequestOpt.map(this::convertToDTO).orElse(null);
    }

    private JobRequestDTO convertToDTO(JobRequest jobRequest) {
        return new JobRequestDTO(
                jobRequest.getRequestId(),
                jobRequest.getProject() != null ? jobRequest.getProject().getProjectId() : null,
                jobRequest.getProject() != null ? jobRequest.getProject().getProjectName() : null,
                jobRequest.getTitle(),
                jobRequest.getPrimarySkillRequired(),
                jobRequest.getSecondarySkillRequired(),
                jobRequest.getTertiarySkillRequired(),
                jobRequest.getExperience(),
                jobRequest.getNumberOfOpenings(),
                jobRequest.getCreatedBy() != null ? jobRequest.getCreatedBy().getEmployeeName() : null,
                jobRequest.getCreatedDate(),
                jobRequest.getStatus(),
                jobRequest.getRoleRequested(),
                jobRequest.getAssignedToPm() != null ? jobRequest.getAssignedToPm().getEmployeeName() : null
        );
    }
}