package com.finance.in.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.in.dto.DashboardResponse;
import com.finance.in.entity.Transaction;
import com.finance.in.repository.TransactionRepository;
import com.finance.in.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService
{
	@Autowired
    private TransactionRepository transactionRepo;
	
	public DashboardResponse getSummary(Long userId)
	{
		List<Transaction> list = transactionRepo.findByUserId(userId);
		double income=list.stream().filter(t->t.getType().equalsIgnoreCase("INCOME")).mapToDouble(Transaction::getAmount).sum();
		double expense=list.stream().filter(t->t.getType().equalsIgnoreCase("EXPENSE")).mapToDouble(Transaction::getAmount).sum();
		return new DashboardResponse(income,expense);
	}
}
