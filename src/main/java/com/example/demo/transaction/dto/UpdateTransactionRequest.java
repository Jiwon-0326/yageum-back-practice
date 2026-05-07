package com.example.demo.transaction.dto;

import lombok.Getter;

@Getter
public class UpdateTransactionRequest {

    private String type;
    private int amount;
    private String category;
    private String memo;
    private String date;
}