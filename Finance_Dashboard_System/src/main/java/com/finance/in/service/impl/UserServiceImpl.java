package com.finance.in.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.in.dto.UserDto;
import com.finance.in.entity.User;
import com.finance.in.repository.UserRepository;
import com.finance.in.service.UserService;
@Service
public class UserServiceImpl implements UserService
{
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public User save(UserDto dto)
	{
		User user=new User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setRole(dto.getRole());
		user.setActive(dto.isActive());
		return userRepository.save(user);
	}
}
