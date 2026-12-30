package com.cinebook.movie.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.cinebook.movie.entity.Movie;
import com.cinebook.movie.service.MovieService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.RequestParam;

import com.cinebook.movie.dto.MovieRequest;
import com.cinebook.movie.dto.MovieResponse;
import com.cinebook.movie.mapper.MovieMapper;
@RestController
@RequestMapping("/api/movies")
@Tag(name = "Movie Management", description = "APIs for managing movies")
public class MovieController {

//	private final MovieService movieService;
//
//	public MovieController(MovieService movieService) {
//		this.movieService = movieService;
//	}
	
	private final MovieService movieService;
	private final MovieMapper movieMapper;

	public MovieController(MovieService movieService, MovieMapper movieMapper) {
	    this.movieService = movieService;
	    this.movieMapper = movieMapper;
	}

	// Add a new movie
	@Operation(summary = "Add a new movie")
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public MovieResponse addMovie(@Valid @RequestBody MovieRequest request) {

	    Movie movie = movieMapper.toEntity(request);

	    Movie savedMovie = movieService.addMovie(movie);

	    return movieMapper.toResponse(savedMovie);
	}

	// Get all movies
	@Operation(summary = "Get all movies with pagination")
	@GetMapping
	public Page<Movie> getAllMovies(@PageableDefault(size = 5, sort = "title") Pageable pageable) {

		return movieService.getAllMovies(pageable);
	}

	@Operation(summary = "Search movies by title")
	@GetMapping("/search")
	public Page<Movie> searchMovies(@RequestParam String title,
			@PageableDefault(size = 5, sort = "title") Pageable pageable) {

		return movieService.searchMovies(title, pageable);
	}

	@Operation(summary = "Filter movies by language")
	@GetMapping("/language")
	public Page<Movie> getMoviesByLanguage(@RequestParam String language,
			@PageableDefault(size = 5, sort = "title") Pageable pageable) {

		return movieService.getMoviesByLanguage(language, pageable);
	}

	@Operation(summary = "Filter movies by status")
	@GetMapping("/status")
	public Page<Movie> getMoviesByStatus(@RequestParam String status,
			@PageableDefault(size = 5, sort = "title") Pageable pageable) {

		return movieService.getMoviesByStatus(status, pageable);
	}

	@Operation(summary = "Filter movies by genre")
	@GetMapping("/genre")
	public Page<Movie> getMoviesByGenre(@RequestParam String genre,
			@PageableDefault(size = 5, sort = "title") Pageable pageable) {

		return movieService.getMoviesByGenre(genre, pageable);
	}

	@Operation(summary = "Filter movies by language, status and genre")
	@GetMapping("/filter")
	public Page<Movie> filterMovies(@RequestParam(required = false) String language,
			@RequestParam(required = false) String status, @RequestParam(required = false) String genre,
			@PageableDefault(size = 5, sort = "title") Pageable pageable) {

		return movieService.filterMovies(language, status, genre, pageable);
	}

	// Get movie by ID
	@Operation(summary = "Get movie by ID")
	@GetMapping("/{id}")
	public Movie getMovieById(@PathVariable UUID id) {
		return movieService.getMovieById(id);
	}

	// Update movie
	@Operation(summary = "Update movie")
	@PutMapping("/{id}")
	public Movie updateMovie(@PathVariable UUID id, @Valid @RequestBody Movie movie) {
		return movieService.updateMovie(id, movie);
	}

	// Delete movie
	@Operation(summary = "Delete movie")
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteMovie(@PathVariable UUID id) {
		movieService.deleteMovie(id);
	}
}