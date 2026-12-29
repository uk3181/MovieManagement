package com.movie.management.repository;

import java.util.List;

import com.movie.management.entity.Seat;

// 좌석 관련 repository
public interface SeatRepository {
	// 좌석 정보 변경
	public abstract boolean updateSeat(Seat seat);
	// 특정 좌석 정보 반환
	public abstract Seat getSeat(int seatId);
	// 전체 좌석 목록 반환
	public abstract List<Seat> getSeats();
}