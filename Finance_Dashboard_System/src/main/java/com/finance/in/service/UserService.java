package com.finance.in.service;

import java.util.List;

import com.finance.in.dto.UserDto;
import com.finance.in.entity.User;

public interface UserService 
{
	UserDto save(UserDto dto);
	List<UserDto>getAll();
	void delete(Long id);
	User updateUser(Long id, UserDto dto);
}
