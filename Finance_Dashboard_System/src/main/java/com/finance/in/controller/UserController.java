package com.finance.in.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.in.dto.UserDto;
import com.finance.in.entity.User;
import com.finance.in.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController 
{
	@Autowired
    private UserService service;
	
	//@PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public UserDto save(@RequestBody @Valid UserDto dto) 
    {
        return service.save(dto);
    }

    @GetMapping
    public List<UserDto> getAll() 
    {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,@RequestBody UserDto dto)
    {
        return service.updateUser(id, dto);
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) 
    {
        service.delete(id);
    }
}
