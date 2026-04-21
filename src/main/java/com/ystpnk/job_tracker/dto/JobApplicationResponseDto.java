package com.ystpnk.job_tracker.dto;

import java.time.LocalDate;

import com.ystpnk.job_tracker.model.ApplicationStatus;

public class JobApplicationResponseDto {

    private Long id;
    private String companyName;
    private String position;
    private ApplicationStatus status;
    private LocalDate dateApplied;
    private String notes;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    public JobApplicationResponseDto() {}

    public JobApplicationResponseDto(Long id, String companyName, String position, ApplicationStatus status,
                                      LocalDate dateApplied, String notes, LocalDate createdAt, LocalDate updatedAt) {
        this.id = id;
        this.companyName = companyName;
        this.position = position;
        this.status = status;
        this.dateApplied = dateApplied;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public LocalDate getDateApplied() { return dateApplied; }
    public void setDateApplied(LocalDate dateApplied) { this.dateApplied = dateApplied; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }
    public LocalDate getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDate updatedAt) { this.updatedAt = updatedAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String companyName;
        private String position;
        private ApplicationStatus status;
        private LocalDate dateApplied;
        private String notes;
        private LocalDate createdAt;
        private LocalDate updatedAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder companyName(String companyName) { this.companyName = companyName; return this; }
        public Builder position(String position) { this.position = position; return this; }
        public Builder status(ApplicationStatus status) { this.status = status; return this; }
        public Builder dateApplied(LocalDate dateApplied) { this.dateApplied = dateApplied; return this; }
        public Builder notes(String notes) { this.notes = notes; return this; }
        public Builder createdAt(LocalDate createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDate updatedAt) { this.updatedAt = updatedAt; return this; }
        public JobApplicationResponseDto build() {
            return new JobApplicationResponseDto(id, companyName, position, status, dateApplied, notes, createdAt, updatedAt);
        }
    }
}