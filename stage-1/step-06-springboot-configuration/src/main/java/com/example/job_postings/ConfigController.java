package com.example.job_postings;

import com.example.job_postings.config.JobPostingConfiguration;
import com.example.job_postings.dto.ConfigDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ConfigController {

    private final JobPostingConfiguration configuration;

    public ConfigController(JobPostingConfiguration configuration) {
        this.configuration = configuration;
    }

    @GetMapping("/info")
    public ResponseEntity<ConfigDto> getInfo() {
        return ResponseEntity.ok(new ConfigDto(configuration.boardName(), configuration.environment(), configuration.maxOpenDays()));
    }
}
