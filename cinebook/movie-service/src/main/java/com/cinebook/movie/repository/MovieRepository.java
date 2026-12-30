package com.cinebook.movie.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cinebook.movie.entity.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, UUID> {

	Page<Movie> findByTitleContainingIgnoreCase(String title, Pageable pageable);

	Page<Movie> findByLanguageIgnoreCase(String language, Pageable pageable);

	Page<Movie> findByStatusIgnoreCase(String status, Pageable pageable);

	@Query(value = "SELECT * FROM movies WHERE :genre = ANY(genres)", countQuery = "SELECT COUNT(*) FROM movies WHERE :genre = ANY(genres)", nativeQuery = true)
	Page<Movie> findByGenre(@Param("genre") String genre, Pageable pageable);

	@Query(value = """
			SELECT * FROM movies
			WHERE (:language IS NULL OR LOWER(language) = LOWER(:language))
			AND (:status IS NULL OR LOWER(status) = LOWER(:status))
			AND (:genre IS NULL OR LOWER(:genre) = ANY(
			    SELECT LOWER(unnest(genres))
			))
			""", countQuery = """
			SELECT COUNT(*) FROM movies
			WHERE (:language IS NULL OR LOWER(language) = LOWER(:language))
			AND (:status IS NULL OR LOWER(status) = LOWER(:status))
			AND (:genre IS NULL OR LOWER(:genre) = ANY(
			    SELECT LOWER(unnest(genres))
			))
			""", nativeQuery = true)
	Page<Movie> filterMovies(@Param("language") String language, @Param("status") String status,
			@Param("genre") String genre, Pageable pageable);
}