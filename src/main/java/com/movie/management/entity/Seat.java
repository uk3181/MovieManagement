package com.movie.management.entity;

// 좌석 정보
public class Seat {
	// 좌석 번호
	private int seatId;
	// 상영 번호
	private int screeningId;
	// 좌석 이름
	private String seatName;
	// 좌석 상태
	private boolean seatStatus;
	
	public Seat(
		int seatId,
		int screeningId,
		String seatName,
		boolean seatStatus
	) {
		this.seatId = seatId;
		this.screeningId = screeningId;
		this.seatName = seatName;
		this.seatStatus = seatStatus;
	}
	
	public void setSeatStatus(boolean seatStatus) {
		this.seatStatus = seatStatus;
	}
	
	public int getSeatId() {
		return this.seatId;
	}
	
	public int getScreeningId() {
		return this.screeningId;
	}
	
	public String getSeatName() {
		return this.seatName;
	}
	
	public boolean getSeatStatus() {
		return this.seatStatus;
	}
}