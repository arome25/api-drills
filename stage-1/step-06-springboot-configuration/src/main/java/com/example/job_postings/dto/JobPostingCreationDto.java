package com.example.job_postings.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record JobPostingCreationDto(
        @NotBlank @Size(min = 1, max = 100) String title,
        @NotBlank String company,
        @NotNull @Min(1) Integer salary,
        @NotNull @Future LocalDate closingDate
        ) {
}
