package com.finance.in.service;

import com.finance.in.dto.UserDto;
import com.finance.in.entity.User;

public interface UserService 
{
	User save(UserDto dto);
}
