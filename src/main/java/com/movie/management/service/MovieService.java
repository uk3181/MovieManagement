package com.movie.management.service;

import java.util.*;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.movie.management.entity.Movie;
import com.movie.management.repository.MovieRepository;

// 영화 관련 service
@Service("movieService")
public class MovieService {
	// 영화 관련 repository
	@Autowired
	@Qualifier("jdbcMovieRepository")
	private MovieRepository movieRepository;
	
	// 특정 영화 정보 반환
	public Movie getMovie(int movieId) {
		return this.movieRepository.getMovie(movieId);
	}
	
	// 전체 영화 목록 반환
	public List<Movie> getMovies() {
		return this.movieRepository.getMovies();
	}
	
	// 검색 조건을 적용한 영화 목록 반환
	public List<Movie> getMovies(
		// 영화 장르
		String category,
		// 영화명 일부
		String subMovieName,
		// 관람 등급
		String rating
	) {
		List<Movie> movies = new ArrayList<>();
		for (Movie movie : this.getMovies()) {
			if (category != null && !movie.getCategory().equals(category))
				continue;
			if (subMovieName != null && !movie.getMovieName().contains(subMovieName))
				continue;
			if (rating != null && !movie.getRating().equals(rating))
				continue;
			movies.add(movie);
		}
		return movies;
	}
}