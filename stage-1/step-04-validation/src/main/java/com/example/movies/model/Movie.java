package com.example.movies.model;

import java.time.Instant;
import java.util.UUID;

public record Movie(UUID id, String title, String director, Integer releaseYear, Integer durationMinutes, Instant createdAt) {
}
