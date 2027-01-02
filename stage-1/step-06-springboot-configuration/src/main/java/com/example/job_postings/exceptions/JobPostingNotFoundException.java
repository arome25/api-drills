package com.example.job_postings.exceptions;

public class JobPostingNotFoundException extends RuntimeException {
    public JobPostingNotFoundException(String message) {
        super("Job posting not found with id: " + message);
    }
}
