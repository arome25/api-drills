package com.example.job_postings;

import com.example.job_postings.model.JobPosting;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class JobPostingRepository {
    private final Map<UUID, JobPosting> jobs = new ConcurrentHashMap<>();

    public List<JobPosting> getAllJobs(){
        return jobs.values().stream().toList();
    }

    public Optional<JobPosting> getJobById(UUID id) {
        return Optional.ofNullable(jobs.get(id));
    }

    public void addJob(JobPosting jobPosting) {
        jobs.put(jobPosting.id(), jobPosting);
    }
}
