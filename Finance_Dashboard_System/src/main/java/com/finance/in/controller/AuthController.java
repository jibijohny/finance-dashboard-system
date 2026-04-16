package com.finance.in.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.in.dto.LoginRequest;
import com.finance.in.entity.User;
import com.finance.in.service.impl.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController
{
	@Autowired
	private AuthService service;
	
	@PostMapping("/register")
	public String register(@RequestBody User user) {
	    return service.register(user);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody LoginRequest req)
	{
		System.out.println("login hit");
		return service.login(req);
	}
	
}
