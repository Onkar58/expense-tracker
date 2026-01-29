package com.example.demo.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.models.Category;
import com.example.demo.models.Income;
import com.example.demo.models.IncomeRequest;
import com.example.demo.models.IncomeResponse;
import com.example.demo.repos.IncomeRepo;

@Service
public class IncomeService {

    private final IncomeRepo incomeRepo;
    private final CategoryService categoryService;

    public IncomeService(
            IncomeRepo IncomeRepo,
            CategoryService categoryService) {
        this.incomeRepo = IncomeRepo;
        this.categoryService = categoryService;
    }

    public IncomeResponse addIncome(IncomeRequest request) {

        if (request.getAmount() == null || request.getAmount() <= 0) {
            throw new IllegalArgumentException("Income must be positive");
        }

        Category category = categoryService.getOrCreate(request.getCategoryName());

        Income income = new Income();
        income.setAmount(request.getAmount());
        income.setCategory(category);
        income.setReceivedAt(LocalDateTime.now());

        return mapToResponse(incomeRepo.save(income));
    }

    private IncomeResponse mapToResponse(Income income) {
        IncomeResponse res = new IncomeResponse();
        res.setId(income.getId());
        res.setAmount(income.getAmount());
        res.setCategoryName(income.getCategory().getName());
        res.setReceivedAt(income.getReceivedAt());
        return res;
    }

    public List<IncomeResponse> getAllIncomes() {
        return this.incomeRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
}
