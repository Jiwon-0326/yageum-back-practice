package com.example.demo.transaction.service;

import com.example.demo.transaction.controller.TransactionResponse;
import com.example.demo.transaction.dto.CreateTransactionRequest;
import com.example.demo.transaction.dto.UpdateTransactionRequest;
import com.example.demo.transaction.entity.AccountTransaction;
import com.example.demo.transaction.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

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
                request.getMerchant(),
                request.getMemo(),
                request.getDate()
        );

        transactionRepository.save(transaction);

        return "saved";
    }

    public List<TransactionResponse> getTransactions() {

        List<AccountTransaction> transactions =
                transactionRepository.findAll();

        return transactions.stream()
                .map(transaction -> new TransactionResponse(
                        transaction.getId(),
                        transaction.getType(),
                        transaction.getAmount(),
                        transaction.getCategory(),
                        transaction.getMerchant(),
                        transaction.getMemo(),
                        transaction.getDate()
                ))
                .toList();
    }

    public List<TransactionResponse> getTransactionsByMonth(String month) {

        List<AccountTransaction> transactions =
                transactionRepository.findByDateStartingWith(month);

        return transactions.stream()
                .map(transaction -> new TransactionResponse(
                        transaction.getId(),
                        transaction.getType(),
                        transaction.getAmount(),
                        transaction.getCategory(),
                        transaction.getMerchant(),
                        transaction.getMemo(),
                        transaction.getDate()
                ))
                .toList();
    }

    @Transactional
    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    @Transactional
    public String updateTransaction(
            Long id,
            UpdateTransactionRequest request
    ) {

        AccountTransaction transaction =
                transactionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("거래 없음"));

        transaction.setType(request.getType());
        transaction.setAmount(request.getAmount());
        transaction.setCategory(request.getCategory());
        transaction.setMerchant(request.getMerchant());
        transaction.setMemo(request.getMemo());
        transaction.setDate(request.getDate());

        return "updated";
    }
}