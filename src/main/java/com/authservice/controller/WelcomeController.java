package com.authservice.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.authservice.entity.User;

@RestController
@RequestMapping("/api/v1/welcome")
//this is dummy page for testing
public class WelcomeController {
	
	//http://localhost:8083/aoi/v1/welcome/message
	
	@GetMapping("/message")
	public String getMessage(@AuthenticationPrincipal User user) {
		System.out.println(user.getName());
		return "welcome1";
	}

	
}
