package com.finance.in.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
    private TransactionService service;

	@PreAuthorize("hasAnyAuthority('ADMIN','ANALYST')")
    @PostMapping
    public TransactionDto save(@RequestBody @Valid TransactionDto dto)
    {
        return service.save(dto);
    }

	@PreAuthorize("hasAnyAuthority('ADMIN','ANALYST')")
	@GetMapping
	public List<TransactionDto> getAllTransactions() {
	    return service.getAllTransactions();
	}
	
	@PreAuthorize("hasAnyAuthority('ADMIN','ANALYST','VIEWER')")
    @GetMapping("/{userId}")
    public List<TransactionDto> getAll(@PathVariable Long userId) 
    {
        return service.getAll(userId);
    }
	
	@PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{id}")
    public String updateTransaction(@PathVariable Long id,@RequestBody TransactionDto dto) 
    {
        service.updateTransaction(id, dto);
        return "update transaction successfully";
        
    }

	@PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) 
    {
        service.delete(id);
        return "transaction deleted successfully";
    }
}
