package com.finance.in.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.in.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController 
{
	@Autowired
    private DashboardService dashboardService;

    // Total Income
    @GetMapping("/income/{userId}")
    public Double getIncome() {
        return dashboardService.getTotalIncome();
    }

    // Total Expense
    @GetMapping("/expense/{userId}")
    public Double getExpense() {
        return dashboardService.getTotalExpense();
    }

    // Balance
    @GetMapping("/balance/{userId}")
    public Double getBalance() {
        return dashboardService.getBalance();
    }
}
