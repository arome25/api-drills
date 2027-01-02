package com.example.job_postings.dto;

public record ConfigDto(
        String boardName,
        String environment,
        Integer maxDaysOpen
) {
}
