package com.example.job_postings.model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record JobPosting(
        UUID id,
        String title,
        String company,
        Integer salary,
        LocalDate closingDate,
        Instant createdAt
) { }
