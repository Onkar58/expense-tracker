package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.IncomeRequest;
import com.example.demo.models.IncomeResponse;
import com.example.demo.services.IncomeService;

@RestController
@RequestMapping("/api/incomes")
@CrossOrigin
public class IncomeController {

    private final IncomeService incomeService;

    public IncomeController(IncomeService incomeService) {
        this.incomeService = incomeService;
    }

    @PostMapping
    public IncomeResponse addIncome(@RequestBody IncomeRequest request) {
        return incomeService.addIncome(request);
    }

    @GetMapping
    public List<IncomeResponse> getAllIncomes() {
    return incomeService.getAllIncomes();
    }
}
