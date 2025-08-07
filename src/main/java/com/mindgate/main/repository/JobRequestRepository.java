package com.mindgate.main.repository;

import com.mindgate.main.domain.JobRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRequestRepository extends JpaRepository<JobRequest, String> {
    
    @Query("SELECT DISTINCT jr.title FROM JobRequest jr WHERE jr.status = 'Approved'")
    List<String> findAllApprovedJobTitles();
    
    @Query("SELECT jr FROM JobRequest jr WHERE jr.title = :title AND jr.status = 'Approved'")
    List<JobRequest> findByTitleAndStatusApproved(String title);
    
    List<JobRequest> findByStatus(String status);
    
    @Query("SELECT jr FROM JobRequest jr WHERE jr.project.projectId = :projectId")
    List<JobRequest> findByProjectId(String projectId);
}