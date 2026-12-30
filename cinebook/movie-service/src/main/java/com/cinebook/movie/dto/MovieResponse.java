package com.cinebook.movie.dto;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public class MovieResponse {

    private UUID movieId;
    private String title;
    private String description;
    private Short durationMinutes;
    private String language;
    private String[] genres;
    private String certification;
    private LocalDate releaseDate;
    private String status;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
	public UUID getMovieId() {
		return movieId;
	}
	public void setMovieId(UUID movieId) {
		this.movieId = movieId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Short getDurationMinutes() {
		return durationMinutes;
	}
	public void setDurationMinutes(Short durationMinutes) {
		this.durationMinutes = durationMinutes;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String[] getGenres() {
		return genres;
	}
	public void setGenres(String[] genres) {
		this.genres = genres;
	}
	public String getCertification() {
		return certification;
	}
	public void setCertification(String certification) {
		this.certification = certification;
	}
	public LocalDate getReleaseDate() {
		return releaseDate;
	}
	public void setReleaseDate(LocalDate releaseDate) {
		this.releaseDate = releaseDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public OffsetDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(OffsetDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

    // Generate getters and setters using Eclipse.
    
}