package com.ystpnk.job_tracker.repository;

import com.ystpnk.job_tracker.model.ApplicationStatus;
import com.ystpnk.job_tracker.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    // Spring сам розуміє, що треба шукати вакансії за полем status!
    List<JobApplication> findByStatus(ApplicationStatus status);
}