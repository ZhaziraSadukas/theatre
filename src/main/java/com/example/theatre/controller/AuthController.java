package com.example.theatre.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

	@GetMapping("/login")
	public String login() {
		return "login";
	}

	@GetMapping("/login/admin")
	public String adminLogin() {
		return "login-admin";
	}

	@GetMapping("/login/client")
	public String clientLogin() {
		return "login-client";
	}
}




