package com.ystpnk.job_tracker.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ystpnk.job_tracker.model.ApplicationStatus;
import com.ystpnk.job_tracker.model.JobApplication;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByStatus(ApplicationStatus status);

    Page<JobApplication> findByStatus(ApplicationStatus status, Pageable pageable);
}