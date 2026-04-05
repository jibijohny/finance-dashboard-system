package com.finance.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finance.in.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction,Integer>
{

}
