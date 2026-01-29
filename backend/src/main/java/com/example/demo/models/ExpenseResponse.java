package com.example.demo.models;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpenseResponse {
    private Long id;
    private Double amount;
    private String categoryName;
    private LocalDateTime createdAt;

}
