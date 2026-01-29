package com.example.demo.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.models.Category;
import com.example.demo.models.Expense;
import com.example.demo.models.ExpenseRequest;
import com.example.demo.models.ExpenseResponse;
import com.example.demo.repos.ExpenseRepo;

@Service
public class ExpenseService {

    private final ExpenseRepo expenseRepository;
    private final CategoryService categoryService;

    public ExpenseService(
            ExpenseRepo expenseRepository,
            CategoryService categoryService) {
        this.expenseRepository = expenseRepository;
        this.categoryService = categoryService;
    }

    public ExpenseResponse addExpense(ExpenseRequest request) {

        if (request.getAmount() == null || request.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        Category category = categoryService.getOrCreate(request.getCategoryName());

        Expense expense = new Expense();
        expense.setAmount(request.getAmount());
        expense.setCategory(category);
        expense.setCreatedAt(LocalDateTime.now());

        return mapToResponse(expenseRepository.save(expense));
    }

    public List<ExpenseResponse> getAllExpenses() {
        return expenseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ExpenseResponse mapToResponse(Expense expense) {
        ExpenseResponse res = new ExpenseResponse();
        res.setId(expense.getId());
        res.setAmount(expense.getAmount());
        res.setCategoryName(expense.getCategory().getName());
        res.setCreatedAt(expense.getCreatedAt());
        return res;
    }
}
