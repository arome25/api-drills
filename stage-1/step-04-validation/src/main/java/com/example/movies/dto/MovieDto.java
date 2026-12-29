package com.example.movies.dto;

import java.util.UUID;

public record MovieDto(UUID id, String title, String director, Integer releaseYear, Integer durationMinutes) {}
