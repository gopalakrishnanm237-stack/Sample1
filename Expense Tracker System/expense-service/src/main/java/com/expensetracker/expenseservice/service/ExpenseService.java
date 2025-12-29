package com.expensetracker.expenseservice.service;

import com.expensetracker.expenseservice.dto.CreateExpenseRequest;
import com.expensetracker.expenseservice.dto.ExpenseResponse;
import com.expensetracker.expenseservice.dto.MonthlyExpenseSummaryResponse;
import org.springframework.data.domain.Page;

public interface ExpenseService {

    ExpenseResponse createExpense(Long userId, CreateExpenseRequest request);

    ExpenseResponse getExpenseById(Long userId, Long id);

    ExpenseResponse updateExpense(Long userId, Long id, CreateExpenseRequest request);

    void deleteExpense(Long userId, Long id);

    Page<ExpenseResponse> getExpenses(Long userId, int page, int size, String category);

    MonthlyExpenseSummaryResponse getMonthlySummary(Long userId, int month, int year);
}
