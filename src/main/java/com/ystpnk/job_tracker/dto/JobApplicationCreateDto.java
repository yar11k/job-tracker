package com.ystpnk.job_tracker.dto;

import com.ystpnk.job_tracker.model.ApplicationStatus;

public class JobApplicationCreateDto {

    private String companyName;
    private String position;
    private ApplicationStatus status;
    private String notes;

    public JobApplicationCreateDto() {}

    public JobApplicationCreateDto(String companyName, String position, ApplicationStatus status, String notes) {
        this.companyName = companyName;
        this.position = position;
        this.status = status;
        this.notes = notes;
    }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String companyName;
        private String position;
        private ApplicationStatus status;
        private String notes;

        public Builder companyName(String companyName) { this.companyName = companyName; return this; }
        public Builder position(String position) { this.position = position; return this; }
        public Builder status(ApplicationStatus status) { this.status = status; return this; }
        public Builder notes(String notes) { this.notes = notes; return this; }
        public JobApplicationCreateDto build() {
            return new JobApplicationCreateDto(companyName, position, status, notes);
        }
    }
}