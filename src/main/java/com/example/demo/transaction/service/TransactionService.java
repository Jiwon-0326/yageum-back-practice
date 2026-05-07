package com.example.demo.transaction.service;

import com.example.demo.transaction.dto.CreateTransactionRequest;
import com.example.demo.transaction.entity.AccountTransaction;
import com.example.demo.transaction.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public String create(CreateTransactionRequest request) {

        AccountTransaction transaction = new AccountTransaction(
                request.getType(),
                request.getAmount(),
                request.getCategory(),
                request.getMemo(),
                request.getDate()
        );

        transactionRepository.save(transaction);

        return "saved";
    }
}