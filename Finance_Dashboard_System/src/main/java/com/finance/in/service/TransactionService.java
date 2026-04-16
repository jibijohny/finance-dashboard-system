package com.finance.in.service;

import java.util.List;

import com.finance.in.dto.TransactionDto;
import com.finance.in.entity.Transaction;

public interface TransactionService 
{
	TransactionDto save(TransactionDto dto);
	List<TransactionDto>getAll(Long userId);
	Transaction getById(Long id);
	void delete(Long id);
	Transaction updateTransaction(Long id, TransactionDto dto);
	List<TransactionDto> getAllTransactions();
 
}
