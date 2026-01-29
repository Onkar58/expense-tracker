package com.example.demo.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DashboardResponse {

    private Double totalIncome;
    private Double totalExpense;
    private Double balance;
    private Double todayExpense;
    private String healthStatus;

}