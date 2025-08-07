package com.mindgate.main.service;

import com.mindgate.main.domain.Candidate;
import com.mindgate.main.domain.JobRequest;
import com.mindgate.main.dto.CandidateDTO;
import com.mindgate.main.repository.CandidateRepository;
import com.mindgate.main.repository.JobRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private JobRequestRepository jobRequestRepository;

    public List<CandidateDTO> getCandidatesByJobRequestId(String jobRequestId) {
        List<Candidate> candidates = candidateRepository.findByJobRequestId(jobRequestId);
        return candidates.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CandidateDTO> getFilteredCandidates(String jobRequestId, boolean skillsMatched) {
        Optional<JobRequest> jobRequestOpt = jobRequestRepository.findById(jobRequestId);
        if (!jobRequestOpt.isPresent()) {
            return new ArrayList<>();
        }

        JobRequest jobRequest = jobRequestOpt.get();
        List<Candidate> candidates = candidateRepository.findByJobRequestId(jobRequestId);

        if (skillsMatched) {
            // Filter candidates whose skills match job requirements
            List<String> requiredSkills = getRequiredSkills(jobRequest);
            return candidates.stream()
                    .filter(candidate -> hasMatchingSkills(candidate, requiredSkills))
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } else {
            // Return all candidates for this job request
            return candidates.stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        }
    }

    public void updateCandidateStatus(List<String> candidateIds, String status) {
        for (String candidateId : candidateIds) {
            Optional<Candidate> candidateOpt = candidateRepository.findById(candidateId);
            if (candidateOpt.isPresent()) {
                Candidate candidate = candidateOpt.get();
                candidate.setStatus(status);
                candidateRepository.save(candidate);
            }
        }
    }

    private List<String> getRequiredSkills(JobRequest jobRequest) {
        List<String> skills = new ArrayList<>();
        if (jobRequest.getPrimarySkillRequired() != null) {
            skills.add(jobRequest.getPrimarySkillRequired());
        }
        if (jobRequest.getSecondarySkillRequired() != null) {
            skills.add(jobRequest.getSecondarySkillRequired());
        }
        if (jobRequest.getTertiarySkillRequired() != null) {
            skills.add(jobRequest.getTertiarySkillRequired());
        }
        return skills;
    }

    private boolean hasMatchingSkills(Candidate candidate, List<String> requiredSkills) {
        List<String> candidateSkills = new ArrayList<>();
        if (candidate.getPrimarySkill() != null) {
            candidateSkills.add(candidate.getPrimarySkill());
        }
        if (candidate.getSecondarySkill() != null) {
            candidateSkills.add(candidate.getSecondarySkill());
        }
        if (candidate.getTertiarySkill() != null) {
            candidateSkills.add(candidate.getTertiarySkill());
        }

        // Check if candidate has at least one matching skill
        return candidateSkills.stream()
                .anyMatch(skill -> requiredSkills.contains(skill));
    }

    private CandidateDTO convertToDTO(Candidate candidate) {
        return new CandidateDTO(
                candidate.getCandidateId(),
                candidate.getName(),
                candidate.getEmail(),
                candidate.getPrimarySkill(),
                candidate.getSecondarySkill(),
                candidate.getTertiarySkill(),
                candidate.getExperience(),
                candidate.getIsInternal(),
                candidate.getStatus(),
                candidate.getResumeLink(),
                candidate.getJobRequest() != null ? candidate.getJobRequest().getRequestId() : null,
                candidate.getJobRequest() != null ? candidate.getJobRequest().getTitle() : null
        );
    }
}