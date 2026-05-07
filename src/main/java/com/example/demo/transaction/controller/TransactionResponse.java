package com.example.demo.transaction.controller;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TransactionResponse {

    private Long id;
    private String type;
    private int amount;
    private String category;
    private String merchant;
    private String memo;
    private String date;
}
