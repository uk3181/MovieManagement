package com.movie.management.controller.movie.reservation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.movie.management.entity.*;
import com.movie.management.service.*;

import jakarta.servlet.http.HttpSession;

// 예매 관련 controller
@Controller
@RequestMapping("/movie/reservation/")
public class ReservationController {
	// 영화 관련 service
	@Autowired
	@Qualifier("movieService")
	private MovieService movieService;
	// 상영 관련 service
	@Autowired
	@Qualifier("screeningService")
	private ScreeningService screeningService;
	// 좌석 관련 service
	@Autowired
	@Qualifier("seatService")
	private SeatService seatService;
	// 예매 관련 service
	@Autowired
	@Qualifier("reservationService")
	private ReservationService reservationService;
	
	@GetMapping("reserve")
	// 좌석 선택 및 예매 신청
	public String reserve(
		@RequestParam(name = "id") int screeningId,
		Model model,
		HttpSession session
	) {
		session.setAttribute("screeningId", screeningId);
		
		Screening screening = this.screeningService.getScreening(screeningId);
		model.addAttribute(
			"movie",
			this.movieService.getMovie(screening.getMovieId())
		);
		model.addAttribute("screening", screening);
		model.addAttribute(
			"seats",
			this.seatService.getDemension2Seats(screeningId)
		);

		return "/movie/reservation/reserve";
	}
	
	// 예매 신청 결과
	@PostMapping("result")
	public String result(
		@RequestParam(name = "customerName", required = false) String customerName,
		@RequestParam(name = "phone", required = false) String phone,
		@RequestParam(name = "ageGroup", required = false) String ageGroup,
		@RequestParam(name = "purposes", required = false) String[] purposes,
		@RequestParam(name = "paymentMethod", required = false) String paymentMethod,
		@RequestParam(name = "seatId", required = false) Integer seatId,
		@RequestParam(name = "type") String type,
		Model model,
		HttpSession session
	) {
		Reservation reservation = null;
		if (type.equals("예매")) {
			if (
				customerName != null
				&& phone != null
				&& purposes != null
				&& paymentMethod != null
			) {
				int screeningId = (int)session.getAttribute("screeningId");
				session.removeAttribute("screeningId");
				int reservationId = this.reservationService.getReservationId();
				boolean reserved = this.reservationService.reserveReservation(
					reservationId,
					screeningId,
					seatId.intValue(),
					customerName,
					phone,
					ageGroup,
					paymentMethod
				);
				reservation = this.reservationService.getReservation(reservationId);

				model.addAttribute("reserved", reserved);
			}
			model.addAttribute("type", "reserve");
		}
		else { // 예매 취소
			int reservationId = (int)session.getAttribute("reservationId");
			session.removeAttribute("reservationId");
			boolean canceled = this.reservationService.cancelReservation(reservationId);
			reservation = this.reservationService.getReservation(reservationId);

			model.addAttribute("canceled", canceled);
			model.addAttribute("type", "cancel");
		}
		model.addAttribute("reservation", reservation);

		return "movie/reservation/result";
	}
	
	// 예매 내역 조회
	@GetMapping("detail")
	public String detail(
		@RequestParam(name = "dataType", required = false) String dataType,
		@RequestParam(name = "data", required = false) String data,
		Model model,
		HttpSession session
	) {
		Movie movie = null;
		Screening screening = null;
		Seat seat = null;
		List<Movie> movies = new ArrayList<>();
		List<Screening> screenings = new ArrayList<>();
		List<Reservation> reservations = new ArrayList<>();
		List<Seat> seats = new ArrayList<>();

		if (data != null) {
			if (dataType.equals("예매 번호")) {
				Reservation reservation = this.reservationService.getReservation(
					Integer.parseInt(data)
				);
				if (reservation != null)
					reservations.add(reservation);
			}
			else if (dataType.equals("예매자 이름"))
				reservations = this.reservationService.getReservationsByCustomerName(data);
			else // 연락처
				reservations = this.reservationService.getReservationsByPhone(data);
			for (Reservation reservation : reservations) {
				screening = this.screeningService.getScreening(
					reservation.getScreeningId()
				);
				movie = this.movieService.getMovie(
					screening.getMovieId()
				);
				seat = this.seatService.getSeat(
					reservation.getSeatId()
				);
				movies.add(movie);
				screenings.add(screening);
				seats.add(seat);
			}
		}

		model.addAttribute("movie", movie);
		model.addAttribute("screening", screening);
		model.addAttribute("seat", seat);
		model.addAttribute("movies", movies);
		model.addAttribute("screenings", screenings);
		model.addAttribute("seats", seats);
		model.addAttribute("reservations", reservations);
		model.addAttribute("dataCount", reservations.size());

		return "movie/reservation/detail";
	}
	
	// 예매 취소
	@GetMapping("cancel")
	public String cancel(
		@RequestParam(name = "id", required = false) Integer reservationId,
		Model model,
		HttpSession session
	) {
		Movie movie = null;
		Screening screening = null;
		Seat seat = null;
		Reservation reservation = null;

		if (reservationId != null) {
			reservation = this.reservationService.getReservation(
				reservationId.intValue()
			);
			if (reservation != null) {
				session.setAttribute("reservationId", reservationId);
				screening = this.screeningService.getScreening(
					reservation.getScreeningId()
				);
				movie = this.movieService.getMovie(
					screening.getMovieId()
				);
				seat = this.seatService.getSeat(
					reservation.getSeatId()
				);
			}
		}

		model.addAttribute("movie", movie);
		model.addAttribute("screening", screening);
		model.addAttribute("seat", seat);
		model.addAttribute("reservation", reservation);

		return "movie/reservation/cancel";
	}
}