package com.movie.management.service;

import java.util.*;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.movie.management.entity.Reservation;
import com.movie.management.repository.ReservationRepository;

// 예매 관련 service
@Service("reservationService")
public class ReservationService {
	// 예매 관련 repository
	@Autowired
	@Qualifier("jdbcReservationRepository")
	private ReservationRepository reservationRepository;
	// 좌석 관련 service
	@Autowired
	@Qualifier("seatService")
	private SeatService seatService;
	
	// 예매
	public boolean reserveReservation(
		int reservationId,
		int screeningId,
		int seatId,
		String customerName,
		String phone,
		String ageGroup,
		String paymentMethod
	) {
		boolean reserved = false;
		Reservation reservation = new Reservation(
			reservationId,
			screeningId,
			seatId,
			customerName,
			phone,
			ageGroup,
			paymentMethod,
			null,
			true
		);
		reserved = this.reservationRepository.saveReservation(reservation);
		if (reserved)
			this.seatService.reserveSeat(seatId);
		return reserved;
	}
	
	// 예매 취소
	public boolean cancelReservation(int reservationId) {
		boolean canceled = false;
		Reservation reservation = getReservation(reservationId);
		reservation.setReservationStatus(false);
		canceled = this.reservationRepository.updateReservation(reservation);
		if (canceled)
			this.seatService.cancelSeat(reservation.getSeatId());
		return canceled;
	}
	
	// 특정 예매 정보 반환
	public Reservation getReservation(int reservationId) {
		return this.reservationRepository.getReservation(reservationId);
	}
	
	// 예매 번호 반환
	public int getReservationId() {
		return this.reservationRepository.getReservations().size() + 1;
	}
	
	// 예매자 이름에 대응되는 예매 목록 반환
	public List<Reservation> getReservationsByCustomerName(String customerName) {
		List<Reservation> reservations = new ArrayList<>();
		for (Reservation reservation : this.getReservations()) {
			if (reservation.getCustomerName().equals(customerName))
				reservations.add(reservation);
		}
		return reservations;
	}
	
	// 연락처에 대응되는 예매 목록 반환
	public List<Reservation> getReservationsByPhone(String phone) {
		List<Reservation> reservations = new ArrayList<>();
		for (Reservation reservation : this.getReservations()) {
			if (reservation.getPhone().equals(phone))
				reservations.add(reservation);
		}
		return reservations;
	}
	
	// 전체 예매 목록 반환
	public List<Reservation> getReservations() {
		return this.reservationRepository.getReservations();
	}
}