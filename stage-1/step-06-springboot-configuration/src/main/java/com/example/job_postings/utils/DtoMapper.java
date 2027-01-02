package com.example.job_postings.utils;

import com.example.job_postings.dto.JobPostingCreationDto;
import com.example.job_postings.dto.JobPostingDto;
import com.example.job_postings.model.JobPosting;

import java.time.Instant;
import java.util.UUID;

public class DtoMapper {

    public static JobPostingDto toDto(JobPosting jobPosting) {
        return new JobPostingDto(
                jobPosting.id(),
                jobPosting.title(),
                jobPosting.company(),
                jobPosting.salary(),
                jobPosting.closingDate()
        );
    }

    public static JobPosting toJobPosting(JobPostingCreationDto jobPostingCreationDto, UUID id, Instant createdAt) {
        return new JobPosting(
                id,
                jobPostingCreationDto.title(),
                jobPostingCreationDto.company(),
                jobPostingCreationDto.salary(),
                jobPostingCreationDto.closingDate(),
                createdAt
        );
    }
}
