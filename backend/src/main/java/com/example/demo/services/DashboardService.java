package com.example.demo.services;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.demo.models.DashboardResponse;
import com.example.demo.repos.ExpenseRepo;
import com.example.demo.repos.IncomeRepo;

@Service
public class DashboardService {

    private final IncomeRepo incomeRepository;
    private final ExpenseRepo expenseRepository;

    public DashboardService(
            IncomeRepo incomeRepository,
            ExpenseRepo expenseRepository
    ) {
        this.incomeRepository = incomeRepository;
        this.expenseRepository = expenseRepository;
    }

    public DashboardResponse getDashboard() {

        Double totalIncome = incomeRepository.sumAll();
        Double totalExpense = expenseRepository.sumAll();
        Double balance = totalIncome - totalExpense;

        // Today's expense
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.plusDays(1).atStartOfDay();

        Double todayExpense =
                expenseRepository.sumBetween(startOfDay, endOfDay);

        DashboardResponse res = new DashboardResponse();
        res.setTotalIncome(totalIncome);
        res.setTotalExpense(totalExpense);
        res.setBalance(balance);
        res.setTodayExpense(todayExpense);
        res.setHealthStatus(calculateHealth(balance, todayExpense));

        return res;
    }

    private String calculateHealth(Double balance, Double todayExpense) {
        if (balance <= 0) return "🔴";
        if (todayExpense > balance * 0.3) return "🟡";
        return "🟢";
    }
}

