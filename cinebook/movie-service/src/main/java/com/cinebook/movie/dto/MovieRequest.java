package com.cinebook.movie.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MovieRequest {

    @NotBlank(message = "Movie title is required")
    @Size(max = 150)
    private String title;

    @Size(max = 2000)
    private String description;

    @NotNull(message = "Movie duration is required")
    @Min(1)
    @Max(600)
    private Short durationMinutes;

    @NotBlank(message = "Movie language is required")
    private String language;

    @NotNull
    @Size(min = 1, message = "At least one genre is required")
    private String[] genres;

    private String certification;

    private LocalDate releaseDate;

    private String status = "ACTIVE";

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

    // Generate getters and setters using Eclipse:
    // Right-click → Source → Generate Getters and Setters.
    
}
