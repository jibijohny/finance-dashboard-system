package com.finance.in.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.in.dto.TransactionDto;
import com.finance.in.entity.Transaction;
import com.finance.in.entity.User;
import com.finance.in.exception.ResourceNotFoundException;
import com.finance.in.repository.TransactionRepository;
import com.finance.in.repository.UserRepository;
import com.finance.in.service.TransactionService;
@Service
public class TransactionServiceImpl implements TransactionService
{
	@Autowired
	private TransactionRepository transactionRepository;
	@Autowired
    private UserRepository userRepository;

	@Override
	public Transaction save(TransactionDto dto)
	{
		Transaction ts=new Transaction();
		ts.setAmount(dto.getAmount());
		ts.setType(dto.getType());
		ts.setCategory(dto.getCategory());
		ts.setDate(dto.getDate());
		ts.setNotes(dto.getNotes());
		User user = userRepository.findById(dto.getuserId())
		        .orElseThrow(() -> new RuntimeException("User not found"));
		ts.setUser(user);
		return transactionRepository.save(ts);
	}
	@Override
	public List<Transaction>getAll()
	{
		return transactionRepository.findAll();
	}
	
	@Override
	public void delete(Integer id,Integer userId)
	{
		// Get user
	    User user = userRepository.findById(userId)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    // ROLE CHECK
	    if (!user.getRole().equalsIgnoreCase("ADMIN")) {
	        throw new RuntimeException("Only ADMIN can delete");
	    }

		Transaction ts=getById(id);
		transactionRepository.delete(ts);
	}
	@Override
	public Transaction getById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
