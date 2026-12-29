package com.movie.management.advice;

import org.aopalliance.intercept.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.movie.management.service.ProxyService;

// 로그 기록 around advice
@Component
public class LogAroundAdvice implements MethodInterceptor {
	// 프록시 관련 service
	@Autowired
	private ProxyService proxyService;
	
	// 매개변수 목록을 문자열 형태로 변환
	private String argsToString(Object[] args) {
		String stringArgs = "[";
		for (int i = 0; i < args.length; i++) {
			stringArgs += args[i].toString();
			if (i != args.length - 1)
				stringArgs += ", ";
		}
		stringArgs += "]";
		return stringArgs;
	}

	@Override
	public Object invoke(MethodInvocation invocation) throws Throwable {
		String proxyContent = "";

		// 1. 핵심 기능 실행 전
		proxyContent += String.format(
			"- 메소드 이름: %s<br/>"
			+ "- 매개변수: %s<br/>",
			invocation.getMethod().getName(),
			this.argsToString(invocation.getArguments())
		);
		long startTime = System.currentTimeMillis();
		
		// 2. 핵심 기능 실행
		Object returnValue = invocation.proceed();
		
		// 3. 핵심 기능 실행 후
		long endTime = System.currentTimeMillis();
		proxyContent += String.format(
			"- 실행 시간: %dms",
			endTime - startTime
		);
		this.proxyService.saveProxy(
			this.proxyService.getProxyId(),
			"로그 기록 프록시",
			proxyContent
		);
		
		return returnValue;
	}
}