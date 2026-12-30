package com.cinebook.movie.mapper;

import org.springframework.stereotype.Component;

import com.cinebook.movie.dto.MovieRequest;
import com.cinebook.movie.dto.MovieResponse;
import com.cinebook.movie.entity.Movie;

@Component
public class MovieMapper {

    public Movie toEntity(MovieRequest request) {

        Movie movie = new Movie();

        movie.setTitle(request.getTitle());
        movie.setDescription(request.getDescription());
        movie.setDurationMinutes(request.getDurationMinutes());
        movie.setLanguage(request.getLanguage());
        movie.setGenres(request.getGenres());
        movie.setCertification(request.getCertification());
        movie.setReleaseDate(request.getReleaseDate());
        movie.setStatus(request.getStatus());

        return movie;
    }

    public MovieResponse toResponse(Movie movie) {

        MovieResponse response = new MovieResponse();

        response.setMovieId(movie.getMovieId());
        response.setTitle(movie.getTitle());
        response.setDescription(movie.getDescription());
        response.setDurationMinutes(movie.getDurationMinutes());
        response.setLanguage(movie.getLanguage());
        response.setGenres(movie.getGenres());
        response.setCertification(movie.getCertification());
        response.setReleaseDate(movie.getReleaseDate());
        response.setStatus(movie.getStatus());
        response.setCreatedAt(movie.getCreatedAt());
        response.setUpdatedAt(movie.getUpdatedAt());

        return response;
    }
}