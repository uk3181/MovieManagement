package com.movie.management.service;

import java.util.*;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.movie.management.entity.Screening;
import com.movie.management.repository.ScreeningRepository;

// 상영 관련 service
@Service("screeningService")
public class ScreeningService {
	// 상영 관련 repository
	@Autowired
	@Qualifier("jdbcScreeningRepository")
	private ScreeningRepository screeningRepository;
	
	// 잔여 좌석 수 감소
	public boolean decreaseAvailableSeats(int screeningId) {
		boolean decreased = false;
		Screening screening = this.getScreening(screeningId);
		screening.setAvailableSeats(
			(short)(screening.getAvailableSeats() - 1)
		);
		decreased = this.screeningRepository.updateScreening(screening);
		return decreased;
	}
	
	// 잔여 좌석 수 증가
	public boolean increaseAvailableSeats(int screeningId) {
		boolean increased = false;
		Screening screening = this.getScreening(screeningId);
		screening.setAvailableSeats(
			(short)(screening.getAvailableSeats() + 1)
		);
		increased = this.screeningRepository.updateScreening(screening);
		return increased;
	}
	
	// 특정 상영 정보 반환
	public Screening getScreening(int screeningId) {
		return this.screeningRepository.getScreening(screeningId);
	}
	
	// 특정 영화 번호에 해당하는 상영 목록 반환
	public List<Screening> getScreenings(int movieId) {
		List<Screening> screenings = new ArrayList<>();
		for (Screening screening : this.getScreenings()) {
			if (screening.getMovieId() == movieId)
				screenings.add(screening);
		}
		return screenings;
	}
	
	// 전체 상영 목록 반환
	public List<Screening> getScreenings() {
		return this.screeningRepository.getScreenings();
	}
}