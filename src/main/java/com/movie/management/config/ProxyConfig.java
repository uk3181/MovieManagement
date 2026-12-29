package com.movie.management.config;

import org.springframework.aop.framework.ProxyFactoryBean;
import org.springframework.beans.factory.annotation.*;
import org.springframework.context.annotation.*;

import com.movie.management.advice.*;
import com.movie.management.service.*;

@Configuration
@ComponentScan({
	"com.movie.management.advice"
})
public class ProxyConfig {
	// 영화 service 프록시
	@Bean
	public MovieService movieServiceProxy(
		@Qualifier("movieService") MovieService target,
		LogAroundAdvice advice
	) {
		ProxyFactoryBean proxy = new ProxyFactoryBean();
		proxy.setTarget(target);
		proxy.addAdvice(advice);
		return (MovieService)proxy.getObject();
	}
	
	// 상영 service 프록시
	@Bean
	public ScreeningService screeningServiceProxy(
		@Qualifier("screeningService") ScreeningService target,
		LogAroundAdvice advice
	) {
		ProxyFactoryBean proxy = new ProxyFactoryBean();
		proxy.setTarget(target);
		proxy.addAdvice(advice);
		return (ScreeningService)proxy.getObject();
	}

	// 좌석 service 프록시
	@Bean
	public SeatService seatServiceProxy(
		@Qualifier("seatService") SeatService target,
		LogAroundAdvice advice
	) {
		ProxyFactoryBean proxy = new ProxyFactoryBean();
		proxy.setTarget(target);
		proxy.addAdvice(advice);
		return (SeatService)proxy.getObject();
	}

	// 예매 service 프록시
	@Bean
	public ReservationService reservationServiceProxy(
		@Qualifier("reservationService") ReservationService target,
		LogAroundAdvice advice
	) {
		ProxyFactoryBean proxy = new ProxyFactoryBean();
		proxy.setTarget(target);
		proxy.addAdvice(advice);
		return (ReservationService)proxy.getObject();
	}
}