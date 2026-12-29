package com.movie.management.entity;

// 영화 정보
public class Movie {
	// 영화 번호
	private int movieId;
	// 영화명
	private String movieName;
	// 장르
	private String category;
	// 상영 시간
	private short runningTime;
	// 관람 등급
	private String rating;
	// 영화 소개
	private String description;
	
	public Movie (
		int movieId,
		String movieName,
		String category,
		short runningTime,
		String rating,
		String description
	) {
		this.movieId = movieId;
		this.movieName = movieName;
		this.category = category;
		this.runningTime = runningTime;
		this.rating = rating;
		this.description = description;
	}
	
	public int getMovieId() {
		return this.movieId;
	}
	
	public String getMovieName() {
		return this.movieName;
	}
	
	public String getCategory() {
		return this.category;
	}
	
	public short getRunningTime() {
		return this.runningTime;
	}
	
	public String getRating() {
		return this.rating;
	}
	
	public String getDescription() {
		return this.description;
	}
}