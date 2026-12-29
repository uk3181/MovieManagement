package com.movie.management.repository.jdbc;

import java.sql.*;
import java.util.*;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.movie.management.entity.Movie;
import com.movie.management.repository.MovieRepository;

// JDBC 기술을 활용한 영화 관련 repository
@Repository("jdbcMovieRepository")
public class JdbcMovieRepository implements MovieRepository {
	@Autowired
	private DataSource dataSource;

	// 특정 영화 정보 반환
	@Override
	public Movie getMovie(int movieId) {
		Movie movie = null;
		String sql = String.format(
			"SELECT * FROM MOVIE "
			+ "WHERE MOVIE_ID = %d",
			movieId
		);
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			if (resultSet.next()) {
				movie = new Movie(
					resultSet.getInt(1),
					resultSet.getString(2),
					resultSet.getString(3),
					resultSet.getShort(4),
					resultSet.getString(5),
					resultSet.getString(6)
				);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return movie;
	}

	// 전체 영화 목록 반환
	@Override
	public List<Movie> getMovies() {
		List<Movie> movies = new ArrayList<>();
		String sql = "SELECT * FROM MOVIE";
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			while (resultSet.next()) {
				Movie movie = new Movie(
					resultSet.getInt(1),
					resultSet.getString(2),
					resultSet.getString(3),
					resultSet.getShort(4),
					resultSet.getString(5),
					resultSet.getString(6)
				);
				movies.add(movie);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return movies;
	}
}