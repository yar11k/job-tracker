package com.ystpnk.job_tracker.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ystpnk.job_tracker.dto.JobApplicationCreateDto;
import com.ystpnk.job_tracker.dto.JobApplicationResponseDto;
import com.ystpnk.job_tracker.dto.JobApplicationUpdateDto;
import com.ystpnk.job_tracker.dto.PageResponse;
import com.ystpnk.job_tracker.model.ApplicationStatus;
import com.ystpnk.job_tracker.service.JobApplicationService;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<PageResponse<JobApplicationResponseDto>> getAll(
            @RequestParam(required = false) ApplicationStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        PageResponse<JobApplicationResponseDto> response = service.getApplications(status, page, size);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobApplicationResponseDto> getById(@PathVariable Long id) {
        JobApplicationResponseDto response = service.getById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<JobApplicationResponseDto> create(@RequestBody JobApplicationCreateDto dto) {
        JobApplicationResponseDto response = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplicationResponseDto> update(
            @PathVariable Long id,
            @RequestBody JobApplicationUpdateDto dto) {

        JobApplicationResponseDto response = service.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}