package com.example.job_postings.dto;

import java.time.LocalDate;
import java.util.UUID;

public record JobPostingDto(
        UUID id,
        String title,
        String company,
        Integer salary,
        LocalDate closingDate
) {
}
