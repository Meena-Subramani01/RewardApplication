package com.demo.reward.service;

import java.util.List;

import com.demo.reward.dto.TransactionRequest;
import com.demo.reward.entity.Transaction;

public interface TransactionService {
	
	public Transaction addTransaction(TransactionRequest request);
	public Transaction getTransaction(Long id);
	public List<Transaction> getAllTransaction();

}
