package com.movie.management.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.*;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan({
	"com.movie.management.service"
})
public class ServiceConfig {
	@Bean
	public DataSource dataSource() {
		DriverManagerDataSource dataSource
			= new DriverManagerDataSource();
		dataSource.setDriverClassName("oracle.jdbc.OracleDriver");
		dataSource.setUrl("jdbc:oracle:thin:@localhost:1521/FREEPDB1");
		dataSource.setUsername("system");
		dataSource.setPassword("288744");
		return (DataSource)dataSource;
	}
}