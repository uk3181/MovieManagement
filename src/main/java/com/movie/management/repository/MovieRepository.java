package com.movie.management.repository;

import java.util.List;

import com.movie.management.entity.Movie;

// 영화 관련 repository
public interface MovieRepository {
	// 특정 영화 정보 반환
	public abstract Movie getMovie(int movieId);
	// 전체 영화 목록 반환
	public abstract List<Movie> getMovies();
}