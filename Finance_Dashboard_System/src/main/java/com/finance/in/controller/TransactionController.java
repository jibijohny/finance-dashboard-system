package com.finance.in.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finance.in.dto.TransactionDto;
import com.finance.in.entity.Transaction;
import com.finance.in.repository.TransactionRepository;
import com.finance.in.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/transactions")
public class TransactionController 
{
	
	@Autowired
	private TransactionService transactionService;
	//create
	@PostMapping
	public Transaction createTransaction(@Valid @RequestBody TransactionDto Dto)
	{
		return transactionService.save(Dto);
	}
	//get
	@GetMapping
	public List<Transaction> getAll()
	{
		return transactionService.getAll();
	}
	
	//get id
	@GetMapping("/{id}")
	public Transaction getById(@PathVariable Integer id)
	{
		return transactionService.getById(id);
	}
	
	//delete
	@DeleteMapping("/{id}/user/{userId}")
	public String delete(@PathVariable Integer id, @PathVariable Integer userId)
	{
	    transactionService.delete(id, userId);
	    return "Transaction deleted successfully";
	}
}
