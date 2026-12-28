package com.example.movies.mapper;

import com.example.movies.dto.MovieCreationDto;
import com.example.movies.dto.MovieDto;
import com.example.movies.model.Movie;

import java.time.Instant;
import java.util.UUID;

public class DtoMapper {
    public static MovieDto toDto(Movie movie) {
        return new MovieDto(movie.id(), movie.title(), movie.director(), movie.releaseYear(), movie.durationMinutes());
    }

    public static Movie toMovie(MovieCreationDto dto, UUID id, Instant createdAt) {
        return new Movie(id, dto.title(), dto.director(), dto.releaseYear(), dto.durationMinutes(), createdAt);
    }
}
