package com.movie.management.repository.jdbc;

import java.sql.*;
import java.util.*;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.movie.management.entity.ProxyData;
import com.movie.management.repository.ProxyRepository;

@Repository
public class JdbcProxyRepository implements ProxyRepository {
	@Autowired
	private DataSource dataSource;

	// 프록시 정보 저장
	@Override
	public boolean saveProxy(ProxyData proxy) {
		boolean saved = false;
		String sql = String.format(
			"INSERT INTO PROXY VALUES ("
				+ "%d, "
				+ "\'%s\', "
				+ "SYSDATE, "
				+ "\'%s\'"
			+ ")",
			proxy.getProxyId(),
			proxy.getProxyName(),
			proxy.getProxyContent()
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

	// 프록시 정보 반환
	@Override
	public ProxyData getProxy(int proxyId) {
		ProxyData proxyData = null;
		String sql = String.format(
			"SELECT * FROM PROXY "
			+ "WHERE PROXY_ID = %d",
			proxyId
		);
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			if (resultSet.next()) {
				proxyData = new ProxyData(
					resultSet.getInt("PROXY_ID"),
					resultSet.getString("PROXY_NAME"),
					resultSet.getTimestamp("EXECUTE_DATE"),
					resultSet.getString("PROXY_CONTENT")
				);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return proxyData;
	}

	// 전체 프록시 목록 반환
	@Override
	public List<ProxyData> getProxies() {
		List<ProxyData> proxies = new ArrayList<>();
		String sql = "SELECT * FROM PROXY";
		
		try (
			Connection connection = this.dataSource.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(sql);
		) {
			while (resultSet.next()) {
				ProxyData proxy = new ProxyData(
					resultSet.getInt("PROXY_ID"),
					resultSet.getString("PROXY_NAME"),
					resultSet.getTimestamp("EXECUTE_DATE"),
					resultSet.getString("PROXY_CONTENT")
				);
				proxies.add(proxy);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return proxies;
	}
}