package com.example.movies;

import com.example.movies.dto.MovieCreationDto;
import com.example.movies.dto.MovieDto;
import com.example.movies.mapper.DtoMapper;
import com.example.movies.model.Movie;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(DtoMapper::toDto)
                .toList();
    }

    public Optional<MovieDto> getMovie(UUID id) {
        return movieRepository.findById(id).map(DtoMapper::toDto);
    }

    public MovieDto saveMovie(MovieCreationDto movieCreationDto) {
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.now();
        Movie movie = DtoMapper.toMovie(movieCreationDto, id, createdAt);
        this.movieRepository.saveMovie(movie);

        return DtoMapper.toDto(movie);
    }
}
