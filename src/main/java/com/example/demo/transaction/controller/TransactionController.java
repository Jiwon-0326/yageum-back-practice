package com.example.demo.transaction.controller;

import com.example.demo.transaction.dto.CreateTransactionRequest;
import com.example.demo.transaction.dto.UpdateTransactionRequest;
import com.example.demo.transaction.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    @GetMapping
    public List<TransactionResponse> getTransactions(
            @RequestParam(required = false) String month
    ) {

        if (month != null) {
            return transactionService.getTransactionsByMonth(month);
        }

        return transactionService.getTransactions();
    }

    @PostMapping
    public String createTransaction(@RequestBody CreateTransactionRequest request) {
        return transactionService.create(request);
    }

    @PutMapping("/{id}")
    public String updateTransaction(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTransactionRequest request
    ) {

        return transactionService.updateTransaction(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return "deleted";
    }
}