package com.ystpnk.job_tracker.service;

import com.ystpnk.job_tracker.dto.JobApplicationCreateDto;
import com.ystpnk.job_tracker.dto.JobApplicationResponseDto;
import com.ystpnk.job_tracker.dto.JobApplicationUpdateDto;
import com.ystpnk.job_tracker.dto.PageResponse;
import com.ystpnk.job_tracker.exception.ResourceNotFoundException;
import com.ystpnk.job_tracker.model.ApplicationStatus;
import com.ystpnk.job_tracker.model.JobApplication;
import com.ystpnk.job_tracker.repository.JobApplicationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobApplicationServiceTest {

    @Mock
    private JobApplicationRepository repository;

    @InjectMocks
    private JobApplicationService service;

    private JobApplication testApplication;

    @BeforeEach
    void setUp() {
        testApplication = JobApplication.builder()
                .id(1L)
                .companyName("Google")
                .position("Java Developer")
                .status(ApplicationStatus.APPLIED)
                .dateApplied(LocalDate.now())
                .notes("Test note")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    void getApplications_shouldReturnPaginatedList() {
        Page<JobApplication> page = new PageImpl<>(List.of(testApplication));
        when(repository.findAll(any(Pageable.class))).thenReturn(page);

        PageResponse<JobApplicationResponseDto> result = service.getApplications(null, 0, 20);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getCompanyName()).isEqualTo("Google");
        assertThat(result.getTotalElements()).isEqualTo(1);
    }

    @Test
    void getApplications_withStatus_shouldFilterByStatus() {
        Page<JobApplication> page = new PageImpl<>(List.of(testApplication));
        when(repository.findByStatus(eq(ApplicationStatus.APPLIED), any(Pageable.class))).thenReturn(page);

        PageResponse<JobApplicationResponseDto> result = service.getApplications(ApplicationStatus.APPLIED, 0, 20);

        assertThat(result.getContent()).hasSize(1);
        verify(repository).findByStatus(eq(ApplicationStatus.APPLIED), any(Pageable.class));
    }

    @Test
    void getById_existingId_shouldReturnDto() {
        when(repository.findById(1L)).thenReturn(Optional.of(testApplication));

        JobApplicationResponseDto result = service.getById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getCompanyName()).isEqualTo("Google");
    }

    @Test
    void getById_nonExistingId_shouldThrowException() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }

    @Test
    void create_shouldSaveAndReturnDto() {
        JobApplicationCreateDto dto = JobApplicationCreateDto.builder()
                .companyName("Microsoft")
                .position("Senior Developer")
                .status(ApplicationStatus.WISHLIST)
                .notes("Dream job")
                .build();

        when(repository.save(any(JobApplication.class))).thenAnswer(invocation -> {
            JobApplication saved = invocation.getArgument(0);
            saved.setId(2L);
            return saved;
        });

        JobApplicationResponseDto result = service.create(dto);

        assertThat(result.getId()).isEqualTo(2L);
        assertThat(result.getCompanyName()).isEqualTo("Microsoft");
        assertThat(result.getDateApplied()).isEqualTo(LocalDate.now());
        verify(repository).save(any(JobApplication.class));
    }

    @Test
    void update_existingId_shouldUpdateFields() {
        JobApplicationUpdateDto dto = JobApplicationUpdateDto.builder()
                .status(ApplicationStatus.INTERVIEW)
                .notes("Updated note")
                .build();

        when(repository.findById(1L)).thenReturn(Optional.of(testApplication));
        when(repository.save(any(JobApplication.class))).thenReturn(testApplication);

        JobApplicationResponseDto result = service.update(1L, dto);

        assertThat(result.getStatus()).isEqualTo(ApplicationStatus.INTERVIEW);
        verify(repository).save(any(JobApplication.class));
    }

    @Test
    void update_nonExistingId_shouldThrowException() {
        JobApplicationUpdateDto dto = JobApplicationUpdateDto.builder().build();
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.update(999L, dto))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_existingId_shouldDelete() {
        when(repository.existsById(1L)).thenReturn(true);
        doNothing().when(repository).deleteById(1L);

        service.delete(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void delete_nonExistingId_shouldThrowException() {
        when(repository.existsById(999L)).thenReturn(false);

        assertThatThrownBy(() -> service.delete(999L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}