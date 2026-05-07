package com.example.demo.transaction.controller;

import com.example.demo.transaction.dto.CreateTransactionRequest;
import com.example.demo.transaction.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    @GetMapping
    public String getTransactions(@RequestParam String month) {
        return "transactions: " + month;
    }

    @PostMapping
    public String createTransaction(@RequestBody CreateTransactionRequest request) {
        return transactionService.create(request);
    }
    @PutMapping("/{id}")
    public String updateTransaction(@PathVariable Long id) {
        return "update " + id;
    }

    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        return "delete " + id;
    }
}