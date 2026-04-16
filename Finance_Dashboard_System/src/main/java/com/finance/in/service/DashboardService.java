package com.finance.in.service;

import com.finance.in.dto.DashboardResponse;

public interface DashboardService 
{
	DashboardResponse getSummary(Long userId);
}
