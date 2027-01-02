package com.example.job_postings;

import com.example.job_postings.config.JobPostingConfiguration;
import com.example.job_postings.dto.ConfigDto;
import com.example.job_postings.dto.JobPostingCreationDto;
import com.example.job_postings.dto.JobPostingDto;
import com.example.job_postings.exceptions.UserNotAuthorizedException;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobPostingController {

    private final JobPostingService jobPostingService;
    private final JobPostingConfiguration configuration;

    public JobPostingController(JobPostingService jobPostingService, JobPostingConfiguration configuration) {
        this.jobPostingService = jobPostingService;
        this.configuration = configuration;
    }

    @GetMapping("")
    public ResponseEntity<List<JobPostingDto>> getAllJobs() {
        return ResponseEntity.ok(this.jobPostingService.getAllJobPosting());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPostingDto> getJobById(@PathVariable UUID id) {
        return ResponseEntity.ok().body(this.jobPostingService.getJobPostingById(id));
    }

    @GetMapping("/info")
    public ResponseEntity<ConfigDto> getInfo() {
        return ResponseEntity.ok(new ConfigDto(
                configuration.boardName(),
                configuration.environment(),
                configuration.maxOpenDays()
        ));
    }

    @PostMapping("")
    public ResponseEntity<JobPostingDto> addJob(
            @Valid @RequestBody JobPostingCreationDto jobPostingCreationDto,
            @RequestHeader(name = "X-Posting-Key", required = false) String key
    ) {
        if (!configuration.postingKey().equals(key)) {
            throw new UserNotAuthorizedException("Provided key does not match.");
        }
        JobPostingDto createdJobPostingDto = this.jobPostingService.addJobPosting(jobPostingCreationDto);
        URI location = URI.create("/api/v1/jobs/" + createdJobPostingDto.id());
        return ResponseEntity.created(location).body(createdJobPostingDto);
    }



}
