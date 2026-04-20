package com.ystpnk.job_tracker.service;

import com.ystpnk.job_tracker.dto.JobApplicationDTO;
import com.ystpnk.job_tracker.model.ApplicationStatus;
import com.ystpnk.job_tracker.model.JobApplication;
import com.ystpnk.job_tracker.repository.JobApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository repository;

    // Отримання всіх АБО фільтрація за статусом
    public List<JobApplication> getApplications(ApplicationStatus status) {
        if (status != null) {
            return repository.findByStatus(status); // Розумний пошук
        }
        return repository.findAll();
    }

    public JobApplication getApplicationById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Вакансію з ID " + id + " не знайдено"));
    }

    // Створення через DTO
    public JobApplication createApplication(JobApplicationDTO dto) {
        JobApplication application = new JobApplication();
        mapDtoToEntity(dto, application); // Переливаємо дані
        application.setDateApplied(LocalDate.now());

        return repository.save(application);
    }

    // Оновлення через DTO
    public JobApplication updateApplication(Long id, JobApplicationDTO dto) {
        JobApplication existing = getApplicationById(id);
        mapDtoToEntity(dto, existing); // Переливаємо нові дані в існуючу вакансію

        return repository.save(existing);
    }

    public void deleteApplication(Long id) {
        repository.deleteById(id);
    }

    // Допоміжний метод, щоб не дублювати код
    private void mapDtoToEntity(JobApplicationDTO dto, JobApplication entity) {
        entity.setCompanyName(dto.getCompanyName());
        entity.setPosition(dto.getPosition());
        entity.setStatus(dto.getStatus());
        entity.setNotes(dto.getNotes());
    }
}