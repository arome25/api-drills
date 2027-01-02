package com.example.job_postings.config;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "app")
@Validated
public record JobPostingConfiguration(
        @NotBlank String boardName,
        @NotBlank String environment,
        @NotNull @Min(1) @Max(365) Integer maxOpenDays,
        @NotBlank String postingKey
) { }
