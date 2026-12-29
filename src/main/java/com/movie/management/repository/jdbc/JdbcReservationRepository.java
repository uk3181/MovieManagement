package com.movie.management.repository.jdbc;

import java.sql.*;
import java.util.*;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.movie.management.entity.Reservation;
import com.movie.management.repository.ReservationRepository;

// JDBC 기술을 활용한 예매 관련 repository
@Repository("jdbcReservationRepository")
public class JdbcReservationRepository implements ReservationRepository {
	@Autowired
	private DataSource dataSource;

	// 예매 정보 저장
	@Override
	public boolean saveReservation(Reservation reservation) {
		boolean saved = false;
		String sql = String.format(
			"INSERT INTO RESERVATION VALUES("
				+ "%d, "
				+ "%d, "
				+ "%d, "
				+ "\'%s\', "
				+ "\'%s\', "
				+ "\'%s\', "
				+ "\'%s\', "
				+ "SYSDATE, "
				+ "\'%s\'"
			+ ")",
			reservation.getReservationId(),
			reservation.getScreeningId(),
			reservation.getSeatId(),
			reservation.getCustomerName(),
			reservation.getPhone(),
			reservation.getAgeGroup(),
			reservation.getPaymentMethod(),
			reservation.getReservationStatus() ? "Y" : "N"
		);

		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
		) {
			saved = (statement.executeUpdate(sql) > 0);
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return saved;
	}

	// 예매 정보 변경
	@Override
	public boolean updateReservation(Reservation reservation) {
		boolean updated = false;
		String sql = String.format(
			"UPDATE RESERVATION SET "
				+ "SCREENING_ID = %d, "
				+ "SEAT_ID = %d, "
				+ "CUSTOMER_NAME = \'%s\', "
				+ "PHONE = \'%s\', "
				+ "AGE_GROUP = \'%s\', "
				+ "PAYMENT_METHOD = \'%s\', "
				+ "RESERVATION_DATE = TO_DATE(\'%s\', \'YYYY-MM-DD\'), "
				+ "RESERVATION_STATUS = \'%s\' "
			+ "WHERE RESERVATION_ID = %d",
			reservation.getScreeningId(),
			reservation.getSeatId(),
			reservation.getCustomerName(),
			reservation.getPhone(),
			reservation.getAgeGroup(),
			reservation.getPaymentMethod(),
			reservation.getReservationDate().toString(),
			reservation.getReservationStatus() ? "Y" : "N",
			reservation.getReservationId()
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

	// 특정 예매 정보 반환
	@Override
	public Reservation getReservation(int reservationId) {
		Reservation reservation = null;
		String sql = String.format(
			"SELECT * FROM RESERVATION "
			+ "WHERE RESERVATION_ID = %d",
			reservationId
		);
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			if (resultSet.next()) {
				reservation = new Reservation(
					resultSet.getInt(1),
					resultSet.getInt(2),
					resultSet.getInt(3),
					resultSet.getString(4),
					resultSet.getString(5),
					resultSet.getString(6),
					resultSet.getString(7),
					resultSet.getDate(8).toLocalDate(),
					resultSet.getString(9).equals("Y")
				);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return reservation;
	}

	// 전체 예매 목록 반환
	@Override
	public List<Reservation> getReservations() {
		List<Reservation> reservations = new ArrayList<>();
		String sql = "SELECT * FROM RESERVATION";
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			while (resultSet.next()) {
				Reservation reservation = new Reservation(
					resultSet.getInt(1),
					resultSet.getInt(2),
					resultSet.getInt(3),
					resultSet.getString(4),
					resultSet.getString(5),
					resultSet.getString(6),
					resultSet.getString(7),
					resultSet.getDate(8).toLocalDate(),
					resultSet.getString(9).equals("Y")
				);
				reservations.add(reservation);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return reservations;
	}
}