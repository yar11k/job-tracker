package com.ystpnk.job_tracker.dto;

import com.ystpnk.job_tracker.model.ApplicationStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class JobApplicationDTO {

    @NotBlank(message = "Назва компанії не може бути порожньою!")
    private String companyName;

    @NotBlank(message = "Посада не може бути порожньою!")
    private String position;

    private ApplicationStatus status;

    @Size(max = 500, message = "Нотатки занадто довгі (максимум 500 символів)")
    private String notes;
}