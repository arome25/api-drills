package com.example.job_postings;

import com.example.job_postings.config.JobPostingConfiguration;
import com.example.job_postings.dto.JobPostingCreationDto;
import com.example.job_postings.dto.JobPostingDto;
import com.example.job_postings.exceptions.ClosingDateTooFarException;
import com.example.job_postings.exceptions.JobPostingNotFoundException;
import com.example.job_postings.model.JobPosting;
import com.example.job_postings.utils.MyClock;
import com.example.job_postings.utils.DtoMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;


import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class JobPostingService {
    private final JobPostingRepository repo;
    private final JobPostingConfiguration config;
    private final Clock clock;

    public JobPostingService(JobPostingRepository jobPostingRepository, JobPostingConfiguration jobPostingConfiguration, Clock clock) {
        this.repo = jobPostingRepository;
        this.config = jobPostingConfiguration;
        this.clock = clock;
    }

    public List<JobPostingDto> getAllJobPosting() {
        return this.repo.getAllJobs()
                .stream()
                .map(DtoMapper::toDto)
                .toList();
    }

    public JobPostingDto getJobPostingById(UUID id) {
        return this.repo.getJobById(id).map(DtoMapper::toDto).orElseThrow(() -> new JobPostingNotFoundException(id.toString()));
    }

    public JobPostingDto addJobPosting(JobPostingCreationDto jobPostingCreationDto) {
        LocalDate latestDate = LocalDate.now(this.clock).plusDays(config.maxOpenDays());
        if (jobPostingCreationDto.closingDate().isAfter(latestDate)) {
            throw new ClosingDateTooFarException("closingDate must be within the maxOpenDays");
        }

        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.now(this.clock);
        JobPosting jobPosting = DtoMapper.toJobPosting(jobPostingCreationDto, id, createdAt);
        this.repo.addJob(jobPosting);
        return DtoMapper.toDto(jobPosting);
    }
}
