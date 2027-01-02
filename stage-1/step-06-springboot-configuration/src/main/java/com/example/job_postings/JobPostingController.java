package com.example.job_postings;

import com.example.job_postings.dto.JobPostingCreationDto;
import com.example.job_postings.dto.JobPostingDto;
import com.example.job_postings.model.JobPosting;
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

    public JobPostingController(JobPostingService jobPostingService) {
        this.jobPostingService = jobPostingService;
    }

    @GetMapping("")
    public ResponseEntity<List<JobPostingDto>> getAllJobs() {
        return ResponseEntity.ok(this.jobPostingService.getAllJobPosting());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPostingDto> getJobById(@PathVariable UUID id) {
        return ResponseEntity.ok().body(this.jobPostingService.getJobPostingById(id));
    }

    @PostMapping("")
    public ResponseEntity<JobPostingDto> addJob(@Valid @RequestBody JobPostingCreationDto jobPostingCreationDto) {
        JobPostingDto createdJobPostingDto = this.jobPostingService.addJobPosting(jobPostingCreationDto);
        URI location = URI.create("/api/v1/jobs/" + createdJobPostingDto.id());
        return ResponseEntity.created(location).body(createdJobPostingDto);
    }

}
