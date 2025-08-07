package com.mindgate.main.repository;

import com.mindgate.main.domain.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, String> {
    
    @Query("SELECT c FROM Candidate c WHERE c.jobRequest.requestId = :jobRequestId")
    List<Candidate> findByJobRequestId(@Param("jobRequestId") String jobRequestId);
    
    List<Candidate> findByStatus(String status);
    
    @Query("SELECT c FROM Candidate c WHERE c.jobRequest.requestId = :jobRequestId AND c.status = :status")
    List<Candidate> findByJobRequestIdAndStatus(@Param("jobRequestId") String jobRequestId, @Param("status") String status);
    
    @Query("SELECT c FROM Candidate c WHERE c.primarySkill = :skill OR c.secondarySkill = :skill OR c.tertiarySkill = :skill")
    List<Candidate> findBySkill(@Param("skill") String skill);
    
    @Query("SELECT c FROM Candidate c WHERE c.jobRequest.requestId = :jobRequestId AND " +
           "(c.primarySkill IN :skills OR c.secondarySkill IN :skills OR c.tertiarySkill IN :skills)")
    List<Candidate> findByJobRequestIdAndSkillsIn(@Param("jobRequestId") String jobRequestId, @Param("skills") List<String> skills);
}