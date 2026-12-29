package com.movie.management.controller.api.proxy;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.movie.management.entity.ProxyData;
import com.movie.management.service.ProxyService;

// 프록시 관련 controller
@Controller
@RequestMapping("/api/proxy/")
public class ApiProxyController {
	// 프록시 관련 service
	@Autowired
	@Qualifier("proxyService")
	private ProxyService proxyService;

	// 특정 프록시 정보 출력
	@GetMapping("detail")
	public String detail(
		@RequestParam(name = "id", required = false) Integer proxyId,
		Model model
	) {
		ProxyData proxy = null;
		if (proxyId != null) {
			proxy = this.proxyService.getProxy(proxyId.intValue());
			model.addAttribute("proxy", proxy);
		}

		return "api/proxy/detail";
	}
	
	// 전체 프록시 목록 출력
	@GetMapping("list")
	public String list(Model model) {
		model.addAttribute("proxies", this.proxyService.getProxies());

		return "api/proxy/list";
	}
}