package com.movie.management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

// 홈 controller
@Controller
@RequestMapping("/")
public class HomeController {
	@GetMapping("")
	public String home() {
		return "/home";
	}
}