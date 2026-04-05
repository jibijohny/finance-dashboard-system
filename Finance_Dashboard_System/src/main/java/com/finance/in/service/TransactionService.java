package com.finance.in.service;

import java.util.List;

import com.finance.in.dto.TransactionDto;
import com.finance.in.entity.Transaction;

public interface TransactionService 
{
	Transaction save(TransactionDto dto);
	List<Transaction>getAll();
	Transaction getById(Integer id);
	void delete(Integer id,Integer userId);
 
}
