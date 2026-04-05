package com.finance.in.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.in.entity.Transaction;
import com.finance.in.repository.TransactionRepository;
import com.finance.in.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService
{
	@Autowired
    private TransactionRepository transactionRepository;
	@Override
    public Double getTotalIncome() 
    {

        List<Transaction> list = transactionRepository.findAll();

        return list.stream()
                .filter(t -> t.getType().equalsIgnoreCase("income"))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
	@Override
    public Double getTotalExpense() 
    {

        List<Transaction> list = transactionRepository.findAll();

        return list.stream()
                .filter(t -> t.getType().equalsIgnoreCase("expense"))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
	@Override
    public Double getBalance()
    {
        return getTotalIncome() - getTotalExpense();
    }
}
