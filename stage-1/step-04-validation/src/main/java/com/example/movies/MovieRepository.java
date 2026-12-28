package com.example.movies;

import com.example.movies.model.Movie;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MovieRepository {
    private final Map<UUID, Movie> movies = new HashMap<UUID, Movie>();

    public List<Movie> findAll() {
        return new ArrayList<>(movies.values());
    }

    public Optional<Movie> findById(UUID id) {
        Movie movie = movies.get(id);
        return Optional.ofNullable(movie);
    }

    public void saveMovie(Movie movie) {
        movies.put(movie.id(), movie);
    }
}
