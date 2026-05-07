package com.example.demo.transaction.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "transactions")
public class AccountTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type;
    private int amount;
    private String category;
    private String memo;
    private String date;
    private String merchant;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public AccountTransaction(
            String type,
            int amount,
            String category,
            String merchant,
            String memo,
            String date
    ) {
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.merchant = merchant;
        this.memo = memo;
        this.date = date;
    }
}