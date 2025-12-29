package com.expensetracker.expenseservice.dto;
public record CategorySummaryResponse(
        String category,
        Double totalAmount
) {}

