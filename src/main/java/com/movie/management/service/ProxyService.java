package com.movie.management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.movie.management.entity.ProxyData;
import com.movie.management.repository.ProxyRepository;

// 프록시 관련 service
@Service("proxyService")
public class ProxyService {
	// 프록시 관련 repository
	@Autowired
	@Qualifier("jdbcProxyRepository")
	private ProxyRepository proxyRepository;
	
	// 프록시 정보 저장
	public boolean saveProxy(
		int proxyId,
		String proxyName,
		String proxyContent
	) {
		return this.proxyRepository.saveProxy(new ProxyData(
			proxyId,
			proxyName,
			null,
			proxyContent
		));
	}
	
	// 프록시 정보 반환
	public ProxyData getProxy(int proxyId) {
		return this.proxyRepository.getProxy(proxyId);
	}
	
	// 프록시 ID 반환
	public int getProxyId() {
		return this.getProxies().size() + 1;
	}
	
	// 전체 프록시 목록 반환
	public List<ProxyData> getProxies() {
		return this.proxyRepository.getProxies();
	}
}