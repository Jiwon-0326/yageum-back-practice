package com.example.demo.transaction.dto;

import lombok.Getter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Getter
public class UpdateTransactionRequest {

    @NotBlank
    private String type;

    @NotNull
    private Integer amount;

    @NotBlank
    private String category;

    private String memo;

    @NotBlank
    private String date;

    private String merchant;
}