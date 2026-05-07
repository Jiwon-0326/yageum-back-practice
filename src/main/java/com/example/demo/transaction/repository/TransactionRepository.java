package com.example.demo.transaction.repository;

import com.example.demo.transaction.entity.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<AccountTransaction, Long> {
    List<AccountTransaction>
    findByDateStartingWith(String month);
}
