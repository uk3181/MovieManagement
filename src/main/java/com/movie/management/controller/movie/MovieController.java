package com.movie.management.controller.movie;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.movie.management.service.MovieService;
import com.movie.management.service.ScreeningService;

// 영화 관련 controller
@Controller
@RequestMapping("/movie/")
public class MovieController {
	// 영화 관련 service
	@Autowired
	@Qualifier("movieService")
	private MovieService movieService;
	// 상영 관련 service
	@Autowired
	@Qualifier("screeningService")
	private ScreeningService screeningService;
	
	// 영화 목록 조회
	@GetMapping("list")
	public String list(
		@RequestParam(name = "category", required = false) String category,
		@RequestParam(name = "name", required = false) String subMovieName,
		@RequestParam(name = "rating", required = false) String rating,
		Model model
	) {
		if (category != null && category.equals(""))
			category = null;
		if (subMovieName != null && subMovieName.equals(""))
			subMovieName = null;
		if (rating != null && rating.equals(""))
			rating = null;

		model.addAttribute(
			"movies",
			this.movieService.getMovies(category, subMovieName, rating)
		);

		return "movie/list";
	}

	// 영화 상세 및 상영 일정 조회
	@GetMapping("detail")
	public String detail(
		@RequestParam(name = "id") int movieId,
		Model model
	) {
		model.addAttribute(
			"movie",
			this.movieService.getMovie(movieId)
		);
		model.addAttribute(
			"screenings",
			this.screeningService.getScreenings(movieId)
		);

		return "movie/detail";
	}
}