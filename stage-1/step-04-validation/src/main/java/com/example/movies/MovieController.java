package com.example.movies;

import com.example.movies.dto.MovieCreationDto;
import com.example.movies.dto.MovieDto;
import com.example.movies.model.Movie;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("")
    public ResponseEntity<List<MovieDto>> getMovies() {
        List<MovieDto> movies = this.movieService.getAllMovies();
        return  ResponseEntity.ok(movies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieDto> getMovieById(@PathVariable UUID id) {
        Optional<MovieDto> movie = this.movieService.getMovie(id);
        return movie.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MovieDto> saveMovie(@Valid @RequestBody MovieCreationDto movieCreationDto) throws URISyntaxException {
        MovieDto movie = this.movieService.saveMovie(movieCreationDto);
        URI location = new URI("/api/v1/movies/" + movie.id());
        return ResponseEntity.created(location).body(movie);
    }

}
