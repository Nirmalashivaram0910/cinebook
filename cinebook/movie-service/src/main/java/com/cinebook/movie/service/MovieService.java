package com.cinebook.movie.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.cinebook.movie.entity.Movie;
import com.cinebook.movie.repository.MovieRepository;

import com.cinebook.movie.exception.MovieNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class MovieService {

	private final MovieRepository movieRepository;

	public MovieService(MovieRepository movieRepository) {
		this.movieRepository = movieRepository;
	}

	public Page<Movie> getAllMovies(Pageable pageable) {
		return movieRepository.findAll(pageable);
	}

	public Page<Movie> searchMovies(String title, Pageable pageable) {
		return movieRepository.findByTitleContainingIgnoreCase(title, pageable);
	}

	public Page<Movie> getMoviesByLanguage(String language, Pageable pageable) {
		return movieRepository.findByLanguageIgnoreCase(language, pageable);
	}
	
	public Page<Movie> getMoviesByStatus(String status, Pageable pageable) {
	    return movieRepository.findByStatusIgnoreCase(status, pageable);
	}
	
	public Page<Movie> getMoviesByGenre(String genre, Pageable pageable) {
	    return movieRepository.findByGenre(genre, pageable);
	}
	
	public Page<Movie> filterMovies(
	        String language,
	        String status,
	        String genre,
	        Pageable pageable) {

	    return movieRepository.filterMovies(
	            language, status, genre, pageable);
	}

	// Add a new movie
	public Movie addMovie(Movie movie) {
		return movieRepository.save(movie);
	}

	// Get all movies
	public List<Movie> getAllMovies() {
		return movieRepository.findAll();
	}

	// Get movie by ID
	public Movie getMovieById(UUID movieId) {
		return movieRepository.findById(movieId)
				.orElseThrow(() -> new MovieNotFoundException("Movie not found with ID: " + movieId));
	}

	// Update movie
	public Movie updateMovie(UUID movieId, Movie updatedMovie) {

		Movie existingMovie = getMovieById(movieId);

		existingMovie.setTitle(updatedMovie.getTitle());
		existingMovie.setDescription(updatedMovie.getDescription());
		existingMovie.setDurationMinutes(updatedMovie.getDurationMinutes());
		existingMovie.setLanguage(updatedMovie.getLanguage());
		existingMovie.setGenres(updatedMovie.getGenres());
		existingMovie.setCertification(updatedMovie.getCertification());
		existingMovie.setReleaseDate(updatedMovie.getReleaseDate());
		existingMovie.setStatus(updatedMovie.getStatus());

		return movieRepository.save(existingMovie);
	}

	// Delete movie
	public void deleteMovie(UUID movieId) {
		Movie existingMovie = getMovieById(movieId);
		movieRepository.delete(existingMovie);
	}
}