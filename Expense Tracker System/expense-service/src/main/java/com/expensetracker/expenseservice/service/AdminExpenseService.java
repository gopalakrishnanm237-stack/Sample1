package com.expensetracker.expenseservice.service;


import com.expensetracker.expenseservice.dto.CategorySummaryResponse;
import com.expensetracker.expenseservice.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AdminExpenseService {

    private final ExpenseRepository expenseRepository;

    public AdminExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public Double getTotalSpent() {
        Double total = expenseRepository.getTotalSpent();
        return total != null ? total : 0.0;
    }

    public List<CategorySummaryResponse> getCategoryWiseSpending() {
        return expenseRepository.getTotalSpentByCategory()
                .stream()
                .map(row ->
                        new CategorySummaryResponse(
                                row[0].toString(),
                                ((BigDecimal) row[1]).doubleValue()
                        )
                )
                .toList();
    }
}

