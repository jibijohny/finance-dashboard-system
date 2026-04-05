package com.finance.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finance.in.entity.User;

public interface UserRepository extends JpaRepository<User,Integer>
{
	
}
