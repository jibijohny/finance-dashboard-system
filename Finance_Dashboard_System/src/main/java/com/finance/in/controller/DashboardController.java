package com.finance.in.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.in.dto.DashboardResponse;
import com.finance.in.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController 
{
	@Autowired
    private DashboardService Service;

	@GetMapping("/{userId}")
    public DashboardResponse getSummary(@PathVariable Long userId) 
	{
        return Service.getSummary(userId);
    }
}
