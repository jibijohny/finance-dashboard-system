package com.finance.in.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.in.dto.UserDto;
import com.finance.in.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController 
{
	@Autowired
	private UserService userService;
	
	@PostMapping
	public ResponseEntity<?>createUser(@Valid @RequestBody UserDto userDto)
	{
		return ResponseEntity.ok(userService.save(userDto));
	}
}
