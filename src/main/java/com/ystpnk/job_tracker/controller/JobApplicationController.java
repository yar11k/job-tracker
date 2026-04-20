package com.ystpnk.job_tracker.controller;

import com.ystpnk.job_tracker.dto.JobApplicationDTO;
import com.ystpnk.job_tracker.model.ApplicationStatus;
import com.ystpnk.job_tracker.model.JobApplication;
import com.ystpnk.job_tracker.service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService service;

    // Додали @RequestParam для фільтрації
    @GetMapping
    public List<JobApplication> getAll(@RequestParam(required = false) ApplicationStatus status) {
        return service.getApplications(status);
    }

    @GetMapping("/{id}")
    public JobApplication getById(@PathVariable Long id) {
        return service.getApplicationById(id);
    }

    // Змінили тип прийнятих даних на DTO
    @PostMapping
    public JobApplication create(@Valid @RequestBody JobApplicationDTO dto) {
        return service.createApplication(dto);
    }

    // Змінили тип прийнятих даних на DTO
    @PutMapping("/{id}")
    public JobApplication update(@PathVariable Long id, @Valid @RequestBody JobApplicationDTO dto) {
        return service.updateApplication(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteApplication(id);
    }
}