package com.movie.management.controller.api;

import java.util.List;

import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.movie.management.entity.*;
import com.movie.management.service.*;

// api 홈 controller
@RestController
@RequestMapping("/api/")
public class ApiHomeController {
	private final ObjectMapper objectMapper
		= new ObjectMapper().findAndRegisterModules();

	// 영화 관련 service
	@Autowired
	@Qualifier("movieService")
	private MovieService movieService;
	// 영화 관련 service 프록시
	@Autowired
	@Qualifier("movieServiceProxy")
	private MovieService movieServiceProxy;
	// 상영 관련 service
	@Autowired
	@Qualifier("screeningService")
	private ScreeningService screeningService;
	// 상영 관련 service 프록시
	@Autowired
	@Qualifier("screeningServiceProxy")
	private ScreeningService screeningServiceProxy;
	// 좌석 관련 service
	@Autowired
	@Qualifier("seatService")
	private SeatService seatService;
	// 좌석 관련 service 프록시
	@Autowired
	@Qualifier("seatServiceProxy")
	private SeatService seatServiceProxy;
	// 예매 관련 service
	@Autowired
	@Qualifier("reservationService")
	private ReservationService reservationService;
	// 예매 관련 service 프록시
	@Autowired
	@Qualifier("reservationServiceProxy")
	private ReservationService reservationServiceProxy;
	
	// 영화 정보 출력
	@GetMapping(value = "movie", produces = "text/plain;charset=UTF-8")
	public String movie(
		@RequestParam(name = "id", required = false) Integer movieId,
		@RequestParam(name = "proxy", defaultValue = "false") boolean proxy
	) {
		MovieService movieService = proxy
			? this.movieServiceProxy
			: this.movieService;
		if (movieId == null) {
			List<Movie> movies = movieService.getMovies();
			if (movies.isEmpty())
				return "영화 목록이 비어 있습니다.";
			else {
				try {
					return this.objectMapper.writeValueAsString(movies);
				}
				catch (JsonProcessingException e) {
					e.printStackTrace();
					return "JSON 문자열 변환 중 문제가 발생했습니다.";
				}
			}
		}
		else {
			Movie movie = movieService.getMovie(movieId.intValue());
			if (movie == null) {
				return String.format(
					"영화 번호가 %d인 영화 정보가 존재하지 않습니다.",
					movieId.intValue()
				);
			}
			else {
				try {
					return this.objectMapper.writeValueAsString(movie);
				}
				catch (JsonProcessingException e) {
					e.printStackTrace();
					return "JSON 문자열 변환 중 문제가 발생했습니다.";
				}
			}
		}
	}

	// 상영 정보 출력
	@GetMapping(value = "screening", produces = "text/plain;charset=UTF-8")
	public String screening(
		@RequestParam(name = "id", required = false) Integer screeningId,
		@RequestParam(name = "proxy", defaultValue = "false") boolean proxy
	) {
		ScreeningService screeningService = proxy
			? this.screeningServiceProxy
			: this.screeningService;
		if (screeningId == null) {
			List<Screening> screenings = screeningService.getScreenings();
			if (screenings.isEmpty())
				return "상영 목록이 비어 있습니다.";
			else {
				try {
					return this.objectMapper.writeValueAsString(screenings);
				}
				catch (JsonProcessingException e) {
					e.printStackTrace();
					return "JSON 문자열 변환 중 문제가 발생했습니다.";
				}
			}
		}
		else {
			Screening screening = screeningService.getScreening(screeningId.intValue());
			if (screening == null) {
				return String.format(
					"상영 번호가 %d인 상영 정보가 존재하지 않습니다.",
					screeningId.intValue()
				);
			}
			else {
				try {
					return this.objectMapper.writeValueAsString(screening);
				}
				catch (JsonProcessingException e) {
					e.printStackTrace();
					return "JSON 문자열 변환 중 문제가 발생했습니다.";
				}
			}
		}
	}

	// 좌석 정보 출력
	@GetMapping(value = "seat", produces = "text/plain;charset=UTF-8")
	public String seat(
		@RequestParam(name = "id", required = false) Integer seatId,
		@RequestParam(name = "proxy", defaultValue = "false") boolean proxy
	) {
		SeatService seatService = proxy
			? this.seatServiceProxy
			: this.seatService;
		if (seatId == null) {
			List<Seat> seats = seatService.getSeats();
			if (seats.isEmpty())
				return "좌석 목록이 비어 있습니다.";
			else {
				try {
					return this.objectMapper.writeValueAsString(seats);
				}
				catch (JsonProcessingException e) {
					e.printStackTrace();
					return "JSON 문자열 변환 중 문제가 발생했습니다.";
				}
			}
		}
		else {
			Seat seat = seatService.getSeat(seatId.intValue());
			if (seat == null) {
				return String.format(
					"좌석 번호가 %d인 좌석 정보가 존재하지 않습니다.",
					seatId.intValue()
				);
			}
			else {
				try {
					return this.objectMapper.writeValueAsString(seat);
				}
				catch (JsonProcessingException e) {
					e.printStackTrace();
					return "JSON 문자열 변환 중 문제가 발생했습니다.";
				}
			}
		}
	}

	// 예매 정보 출력
	@GetMapping(value = "reservation", produces = "text/plain;charset=UTF-8")
	public String reservation(
		@RequestParam(name = "id", required = false) Integer reservationId,
		@RequestParam(name = "proxy", defaultValue = "false") boolean proxy
	) {
		ReservationService reservationService = proxy
			? this.reservationServiceProxy
			: this.reservationService;
		if (reservationId == null) {
			List<Reservation> reservations = reservationService.getReservations();
			if (reservations.isEmpty())
				return "예매 목록이 비어 있습니다.";
			else {
				try {
					return this.objectMapper.writeValueAsString(reservations);
				}
				catch (JsonProcessingException e) {
					e.printStackTrace();
					return "JSON 문자열 변환 중 문제가 발생했습니다.";
				}
			}
		}
		else {
			Reservation reservation = reservationService.getReservation(reservationId.intValue());
			if (reservation == null) {
				return String.format(
					"예매 번호가 %d인 예매 정보가 존재하지 않습니다.",
					reservationId.intValue()
				);
			}
			else {
				try {
					return this.objectMapper.writeValueAsString(reservation);
				}
				catch (JsonProcessingException e) {
					e.printStackTrace();
					return "JSON 문자열 변환 중 문제가 발생했습니다.";
				}
			}
		}
	}
}