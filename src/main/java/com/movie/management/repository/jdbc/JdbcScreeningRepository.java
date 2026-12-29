package com.movie.management.repository.jdbc;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.movie.management.entity.Screening;
import com.movie.management.repository.ScreeningRepository;

// JDBC 기술을 활용한 상영 관련 repository
@Repository("jdbcScreeningRepository")
public class JdbcScreeningRepository implements ScreeningRepository {
	@Autowired
	private DataSource dataSource;

	// 상영 정보 변경
	@Override
	public boolean updateScreening(Screening screening) {
		boolean updated = false;
		String sql = String.format(
			"UPDATE SCREENING SET "
				+ "MOVIE_ID = %d, "
				+ "SCREEN_DATE = TO_DATE(\'%s\', \'YYYY-MM-DD HH24:MI:SS\'), "
				+ "SCREEN_NAME = \'%s\', "
				+ "TOTAL_SEATS = %d, "
				+ "AVAILABLE_SEATS = %d "
			+ "WHERE SCREENING_ID = %d",
			screening.getMovieId(),
			new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(screening.getScreenDate()),
			screening.getScreenName(),
			screening.getTotalSeats(),
			screening.getAvailableSeats(),
			screening.getScreeningId()
		);
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
		) {
			updated = (statement.executeUpdate(sql) > 0);
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return updated;
	}

	// 특정 상영 정보 반환
	@Override
	public Screening getScreening(int screeningId) {
		Screening screening = null;
		String sql = String.format(
			"SELECT * FROM SCREENING "
			+ "WHERE SCREENING_ID = %d",
			screeningId
		);
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			if (resultSet.next()) {
				screening = new Screening(
					resultSet.getInt(1),
					resultSet.getInt(2),
					resultSet.getTimestamp(3),
					resultSet.getString(4),
					resultSet.getShort(5),
					resultSet.getShort(6)
				);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return screening;
	}

	// 전체 상영 목록 반환
	@Override
	public List<Screening> getScreenings() {
		List<Screening> screenings = new ArrayList<>();
		String sql = "SELECT * FROM SCREENING";
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			while (resultSet.next()) {
				Screening screening = new Screening(
					resultSet.getInt(1),
					resultSet.getInt(2),
					resultSet.getTimestamp(3),
					resultSet.getString(4),
					resultSet.getShort(5),
					resultSet.getShort(6)
				);
				screenings.add(screening);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return screenings;
	}
}