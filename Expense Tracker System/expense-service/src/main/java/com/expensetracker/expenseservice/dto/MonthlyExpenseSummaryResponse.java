package com.expensetracker.expenseservice.dto;

import java.util.List;

public record MonthlyExpenseSummaryResponse(
        int month,
        int year,
        Double totalSpent,
        List<CategorySummaryResponse> categories
) {}

