package com.movie.management.repository;

import java.util.List;

import com.movie.management.entity.Screening;

// 상영 관련 repository
public interface ScreeningRepository {
	// 상영 정보 변경
	public abstract boolean updateScreening(Screening screening);
	// 특정 상영 정보 반환
	public abstract Screening getScreening(int screeningId);
	// 전체 상영 목록 반환
	public abstract List<Screening> getScreenings();
}