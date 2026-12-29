package com.movie.management.entity;

import java.time.LocalDate;

// 예매 정보
public class Reservation {
	// 예매 번호
	private int reservationId;
	// 상영 번호
	private int screeningId;
	// 좌석 번호
	private int seatId;
	// 예매자 이름
	private String customerName;
	// 연락처
	private String phone;
	// 연령대
	private String ageGroup;
	// 결제 수단
	private String paymentMethod;
	// 예매일
	private LocalDate reservationDate;
	// 예매 상태
	private boolean reservationStatus;
	
	public Reservation(
		int reservationId,
		int screeningId,
		int seatId,
		String customerName,
		String phone,
		String ageGroup,
		String paymentMethod,
		LocalDate reservationDate,
		boolean reservationStatus
	) {
		this.reservationId = reservationId;
		this.screeningId = screeningId;
		this.seatId = seatId;
		this.customerName = customerName;
		this.phone = phone;
		this.ageGroup = ageGroup;
		this.paymentMethod = paymentMethod;
		this.reservationDate = reservationDate;
		this.reservationStatus = reservationStatus;
	}
	
	public void setReservationStatus(boolean reservationStatus) {
		this.reservationStatus = reservationStatus;
	}
	
	public int getReservationId() {
		return this.reservationId;
	}
	
	public int getScreeningId() {
		return this.screeningId;
	}
	
	public int getSeatId() {
		return this.seatId;
	}
	
	public String getCustomerName() {
		return this.customerName;
	}
	
	public String getPhone() {
		return this.phone;
	}
	
	public String getAgeGroup() {
		return this.ageGroup;
	}
	
	public String getPaymentMethod() {
		return this.paymentMethod;
	}
	
	public LocalDate getReservationDate() {
		return this.reservationDate;
	}
	
	public boolean getReservationStatus() {
		return this.reservationStatus;
	}
}