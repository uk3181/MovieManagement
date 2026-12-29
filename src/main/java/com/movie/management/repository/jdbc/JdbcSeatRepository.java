package com.movie.management.repository.jdbc;

import java.sql.*;
import java.util.*;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.movie.management.entity.Seat;
import com.movie.management.repository.SeatRepository;

// JDBC 기술을 활용한 좌석 관련 repository
@Repository("jdbcSeatRepository")
public class JdbcSeatRepository implements SeatRepository {
	@Autowired
	private DataSource dataSource;

	// 좌석 정보 변경
	@Override
	public boolean updateSeat(Seat seat) {
		boolean updated = false;
		String sql = String.format(
			"UPDATE SEAT SET "
				+ "SCREENING_ID = %d, "
				+ "SEAT_NAME = \'%s\', "
				+ "SEAT_STATUS = \'%s\' "
			+ "WHERE SEAT_ID = %d",
			seat.getScreeningId(),
			seat.getSeatName(),
			seat.getSeatStatus() ? "Y" : "N",
			seat.getSeatId()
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

	// 특정 좌석 정보 반환
	@Override
	public Seat getSeat(int seatId) {
		Seat seat = null;
		String sql = String.format(
			"SELECT * FROM SEAT "
			+ "WHERE SEAT_ID = %d",
			seatId
		);
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			if (resultSet.next()) {
				seat = new Seat(
					resultSet.getInt(1),
					resultSet.getInt(2),
					resultSet.getString(3),
					resultSet.getString(4).equals("Y")
				);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return seat;
	}

	// 전체 좌석 목록 반환
	@Override
	public List<Seat> getSeats() {
		List<Seat> seats = new ArrayList<>();
		String sql = "SELECT * FROM SEAT";
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			while (resultSet.next()) {
				Seat seat = new Seat(
					resultSet.getInt(1),
					resultSet.getInt(2),
					resultSet.getString(3),
					resultSet.getString(4).equals("Y")
				);
				seats.add(seat);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return seats;
	}
}