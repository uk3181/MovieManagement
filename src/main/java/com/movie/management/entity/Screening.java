package com.movie.management.entity;

import java.sql.Timestamp;

// 상영 정보
public class Screening {
	// 상영 번호
	private int screeningId;
	// 영화 번호
	private int movieId;
	// 상영 날짜 및 시간
	private Timestamp screenDate;
	// 상영관 이름
	private String screenName;
	// 전체 좌석 수
	private short totalSeats;
	// 잔여 좌석 수
	private short availableSeats;
	
	public Screening(
		int screeningId,
		int movieId,
		Timestamp screenDate,
		String screenName,
		short totalSeats,
		short availableSeats
	) {
		this.screeningId = screeningId;
		this.movieId = movieId;
		this.screenDate = screenDate;
		this.screenName = screenName;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
	}
	
	public void setAvailableSeats(short availableSeats) {
		this.availableSeats = availableSeats;
	}
	
	public int getScreeningId() {
		return this.screeningId;
	}
	
	public int getMovieId() {
		return this.movieId;
	}
	
	public Timestamp getScreenDate() {
		return this.screenDate;
	}
	
	public String getScreenName() {
		return this.screenName;
	}
	
	public short getTotalSeats() {
		return this.totalSeats;
	}
	
	public short getAvailableSeats() {
		return this.availableSeats;
	}
}