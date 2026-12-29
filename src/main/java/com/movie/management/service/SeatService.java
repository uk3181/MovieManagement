package com.movie.management.service;

import java.util.*;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.movie.management.entity.Seat;
import com.movie.management.repository.SeatRepository;

// 좌석 관련 service
@Service("seatService")
public class SeatService {
	// 좌석 관련 repository
	@Autowired
	@Qualifier("jdbcSeatRepository")
	private SeatRepository seatRepository;
	// 상영 관련 service
	@Autowired
	@Qualifier("screeningService")
	private ScreeningService screeningService;
	
	// 좌석 예매
	public boolean reserveSeat(int seatId) {
		boolean reserved = false;
		Seat seat = this.getSeat(seatId);
		seat.setSeatStatus(false);
		reserved = this.seatRepository.updateSeat(seat);
		if (reserved) {
			this.screeningService.decreaseAvailableSeats(
				seat.getScreeningId()
			);
		}
		return reserved;
	}
	
	// 좌석 예매 취소
	public boolean cancelSeat(int seadId) {
		boolean reserved = false;
		Seat seat = this.getSeat(seadId);
		seat.setSeatStatus(true);
		reserved = this.seatRepository.updateSeat(seat);
		if (reserved) {
			this.screeningService.increaseAvailableSeats(
				seat.getScreeningId()
			);
		}
		return reserved;
	}
	
	// 특정 좌석 정보 반환
	public Seat getSeat(int seatId) {
		return this.seatRepository.getSeat(seatId);
	}
	
	// 상영 정보에 따른 좌석 목록을 이차원 형태로 반환
	public List<List<Seat>> getDemension2Seats(int screeningId) {
		List<List<Seat>> seats = new ArrayList<>();
		List<Seat> allSeats = this.getSeats(screeningId);
		byte rows = (byte)(Math.ceil(allSeats.size() / 10.0));
		byte cols = 10;
		for (byte i = 0; i < rows; i++) {
			List<Seat> rowSeats = new ArrayList<>();
			for (byte j = 0; j < cols; j++) {
				try {
					rowSeats.add(allSeats.get(i * cols + j));
				}
				catch (IndexOutOfBoundsException e) {
					break;
				}
			}
			seats.add(rowSeats);
		}
		return seats;
	}
	
	// 전체 좌석 목록 반환
	public List<Seat> getSeats() {
		return this.seatRepository.getSeats();
	}
	
	// 상영 정보에 따른 좌석 목록 반환
	public List<Seat> getSeats(int screeningId) {
		List<Seat> seats = new ArrayList<>();
		for (Seat seat : this.getSeats()) {
			if (seat.getScreeningId() == screeningId)
				seats.add(seat);
		}
		return seats;
	}
}