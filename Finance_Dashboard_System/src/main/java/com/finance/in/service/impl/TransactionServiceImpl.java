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
import com.finance.in.mapper.Mapper;
import com.finance.in.repository.TransactionRepository;
import com.finance.in.repository.UserRepository;
import com.finance.in.service.TransactionService;
@Service
public class TransactionServiceImpl implements TransactionService
{
	@Autowired
	private TransactionRepository transactionRepo;
	@Autowired
    private UserRepository userRepo;

	public TransactionDto save(TransactionDto dto)
	{
		User user = userRepo.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
		Transaction t=Mapper.toEntity(dto, user);
		transactionRepo.save(t);
		return dto;
	}
	
	public List<TransactionDto> getAllTransactions() {
	    return transactionRepo.findAll().stream().map(t -> {
	        TransactionDto dto = new TransactionDto();
	        dto.setId(t.getId());
	        dto.setAmount(t.getAmount());
	        dto.setType(t.getType());
	        dto.setDate(t.getDate());
	        return dto;
	    }).toList();
	}
	
	public List<TransactionDto>getAll(Long userId)
	{
		return transactionRepo.findByUserId(userId).stream().map(t->
		{
			TransactionDto dto=new TransactionDto();
			dto.setId(t.getId());
			dto.setAmount(t.getAmount());
			dto.setType(t.getType());
			dto.setCategory(t.getCategory());
			dto.setDate(t.getDate());
			dto.setNotes(t.getNotes());
			return dto;
		}).toList();
	}
	
	@Override
	public Transaction updateTransaction(Long id, TransactionDto dto) {

	    Transaction transaction = transactionRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Transaction not found"));

	    // 🔁 Update fields
	    transaction.setAmount(dto.getAmount());
	    transaction.setType(dto.getType());
	    transaction.setDate(dto.getDate());
	    transaction.setCategory(dto.getCategory());
	    transaction.setNotes(dto.getNotes());

	    return transactionRepo.save(transaction);
	}
	public void delete(Long id)
	{
		transactionRepo.deleteById(id);
	}
	@Override
	public Transaction getById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	
}
