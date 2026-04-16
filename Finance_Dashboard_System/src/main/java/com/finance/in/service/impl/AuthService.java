package com.finance.in.service.impl;

import com.finance.in.entity.User; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.in.dto.LoginRequest;
import com.finance.in.repository.UserRepository;
import com.finance.in.security.JwtUtil;

@Service
public class AuthService
{
	@Autowired
	private UserRepository repo;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	public String register(User user) 
	{
		user.setRole("VIEWER");  //even if postman sends admin ,it always save viewer 
		user.setActive(true);
	    repo.save(user);
	    return "User registered successfully";
	}
	
	public String login(LoginRequest req)
	{
	    User user = repo.findByEmail(req.getEmail())
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    if (!user.getPassword().equals(req.getPassword())) {
	        throw new RuntimeException("Invalid password");
	    }

	    String token=jwtUtil.generateToken(user.getEmail(), user.getRole());
	    return "Login successful. Token: " + token;
	}
}
