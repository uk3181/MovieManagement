package com.movie.management.repository;

import java.util.List;

import com.movie.management.entity.ProxyData;

// 프록시 관련 repository
public interface ProxyRepository {
	// 프록시 정보 저장
	public abstract boolean saveProxy(ProxyData proxy);
	// 프록시 정보 반환
	public abstract ProxyData getProxy(int proxyId);
	// 전체 프록시 목록 반환
	public abstract List<ProxyData> getProxies();
}