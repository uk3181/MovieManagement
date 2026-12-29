package com.movie.management.entity;

import java.sql.Timestamp;

// 프록시 정보
public class ProxyData {
	// 프록시 번호
	private int proxyId;
	// 프록시 이름
	private String proxyName;
	// 실행 시점
	private Timestamp executeDate;
	// 프록시 내용
	private String proxyContent;
	
	public ProxyData(
		int proxyId,
		String proxyName,
		Timestamp executeDate,
		String proxyContent
	) {
		this.proxyId = proxyId;
		this.proxyName = proxyName;
		this.executeDate = executeDate;
		this.proxyContent = proxyContent;
	}
	
	public int getProxyId() {
		return this.proxyId;
	}
	
	public String getProxyName() {
		return this.proxyName;
	}
	
	public Timestamp getExecuteDate() {
		return this.executeDate;
	}
	
	public String getProxyContent() {
		return this.proxyContent;
	}
}