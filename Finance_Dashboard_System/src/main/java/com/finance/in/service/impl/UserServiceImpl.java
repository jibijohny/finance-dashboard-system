package com.finance.in.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.in.dto.UserDto;
import com.finance.in.entity.User;
import com.finance.in.mapper.Mapper;
import com.finance.in.repository.UserRepository;
import com.finance.in.service.UserService;
@Service
public class UserServiceImpl implements UserService
{
	
	@Autowired
	private UserRepository userRepo;
	
	public UserDto save(UserDto dto)
	{
		User user=Mapper.toEntity(dto);
		User savedUser = userRepo.save(user);   // ✅ SAVE
	    return Mapper.toDto(savedUser);
	}
	
	public List<UserDto>getAll()
	{
		return userRepo.findAll().stream().map(u->
		{
			UserDto dto=new UserDto();
			dto.setId(u.getId());
			dto.setName(u.getName());
			dto.setEmail(u.getEmail());
			dto.setRole(u.getRole());
			dto.setActive(u.isActive());
			return dto;
		}).toList();
	}
	
	@Override
	public User updateUser(Long id, UserDto dto) {

	    User user = userRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    user.setName(dto.getName());
	    user.setEmail(dto.getEmail());
	    user.setRole(dto.getRole());
	    user.setActive(dto.isActive());

	    return userRepo.save(user);
	}
	public void delete(Long id)
	{
		userRepo.deleteById(id);
	}

	
}
