package com.example.movies.dto;

import jakarta.validation.constraints.*;

public record MovieCreationDto(
        @NotBlank @Size(max=100) String title,
        @NotBlank String director,
        @NotNull @Min(1888) @Max(2100) Integer releaseYear,
        @NotNull @Min(1) @Max(600) Integer durationMinutes
) { }
