package com.example.events.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record EventCreationDto(
        @NotBlank @Size(min = 1, max = 100) String name,
        @NotBlank String location,
        @NotNull @Future LocalDate date,
        @NotNull @Min(1) @Max(500) Integer capacity
) {
}
