package com.movie.management.repository;

import java.util.List;

import com.movie.management.entity.Reservation;

// 예매 관련 repository
public interface ReservationRepository {
	// 예매 정보 저장
	public abstract boolean saveReservation(Reservation reservation);
	// 예매 정보 변경
	public abstract boolean updateReservation(Reservation reservation);
	// 특정 예매 정보 반환
	public abstract Reservation getReservation(int reservationId);
	// 전체 예매 목록 반환
	public abstract List<Reservation> getReservations();
}