package com.ystpnk.job_tracker.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ystpnk.job_tracker.dto.JobApplicationCreateDto;
import com.ystpnk.job_tracker.dto.JobApplicationResponseDto;
import com.ystpnk.job_tracker.dto.JobApplicationUpdateDto;
import com.ystpnk.job_tracker.dto.PageResponse;
import com.ystpnk.job_tracker.exception.ResourceNotFoundException;
import com.ystpnk.job_tracker.model.ApplicationStatus;
import com.ystpnk.job_tracker.model.JobApplication;
import com.ystpnk.job_tracker.repository.JobApplicationRepository;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public PageResponse<JobApplicationResponseDto> getApplications(
            ApplicationStatus status, int page, int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("dateApplied").descending());
        Page<JobApplication> applicationPage;

        if (status != null) {
            applicationPage = repository.findByStatus(status, pageable);
        } else {
            applicationPage = repository.findAll(pageable);
        }

        List<JobApplicationResponseDto> content = applicationPage.getContent()
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());

        return PageResponse.<JobApplicationResponseDto>builder()
                .content(content)
                .page(applicationPage.getNumber())
                .size(applicationPage.getSize())
                .totalElements(applicationPage.getTotalElements())
                .totalPages(applicationPage.getTotalPages())
                .first(applicationPage.isFirst())
                .last(applicationPage.isLast())
                .build();
    }

    @Transactional(readOnly = true)
    public JobApplicationResponseDto getById(Long id) {
        JobApplication application = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заявку", id));
        return toResponseDto(application);
    }

    @Transactional
    public JobApplicationResponseDto create(JobApplicationCreateDto dto) {
        JobApplication application = JobApplication.builder()
                .companyName(dto.getCompanyName())
                .position(dto.getPosition())
                .status(dto.getStatus())
                .notes(dto.getNotes())
                .dateApplied(LocalDate.now())
                .build();

        JobApplication saved = repository.save(application);
        return toResponseDto(saved);
    }

    @Transactional
    public JobApplicationResponseDto update(Long id, JobApplicationUpdateDto dto) {
        JobApplication existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заявку", id));

        if (dto.getCompanyName() != null) {
            existing.setCompanyName(dto.getCompanyName());
        }
        if (dto.getPosition() != null) {
            existing.setPosition(dto.getPosition());
        }
        if (dto.getStatus() != null) {
            existing.setStatus(dto.getStatus());
        }
        if (dto.getNotes() != null) {
            existing.setNotes(dto.getNotes());
        }

        JobApplication updated = repository.save(existing);
        return toResponseDto(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Заявку", id);
        }
        repository.deleteById(id);
    }

    private JobApplicationResponseDto toResponseDto(JobApplication entity) {
        return JobApplicationResponseDto.builder()
                .id(entity.getId())
                .companyName(entity.getCompanyName())
                .position(entity.getPosition())
                .status(entity.getStatus())
                .dateApplied(entity.getDateApplied())
                .notes(entity.getNotes())
                .createdAt(entity.getCreatedAt() != null ? entity.getCreatedAt().toLocalDate() : null)
                .updatedAt(entity.getUpdatedAt() != null ? entity.getUpdatedAt().toLocalDate() : null)
                .build();
    }
}