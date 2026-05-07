package com.example.demo.transaction.dto;

public class CreateTransactionRequest {
    private String type;     // income / expense
    private int amount;
    private String category;
    private String memo;
    private String date;     // 일단 String으로 시작

    public String getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getMemo() {
        return memo;
    }

    public String getDate() {
        return date;
    }
}
