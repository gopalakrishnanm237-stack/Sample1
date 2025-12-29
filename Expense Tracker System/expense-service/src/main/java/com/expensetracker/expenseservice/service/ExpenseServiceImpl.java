package com.expensetracker.expenseservice.service;

import com.expensetracker.expenseservice.dto.*;
import com.expensetracker.expenseservice.entity.Expense;
import com.expensetracker.expenseservice.exception.ResourceNotFoundException;
import com.expensetracker.expenseservice.repository.ExpenseRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Override
    public ExpenseResponse createExpense(Long userId, CreateExpenseRequest request) {
        Expense expense = new Expense();
        expense.setUserId(userId);
        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setCreatedAt(LocalDateTime.now());

        return mapToResponse(expenseRepository.save(expense));
    }

    @Override
    public ExpenseResponse getExpenseById(Long userId, Long id) {
        return mapToResponse(getExpenseForUser(userId, id));
    }

    @Override
    public ExpenseResponse updateExpense(Long userId, Long id, CreateExpenseRequest request) {
        Expense expense = getExpenseForUser(userId, id);

        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setUpdatedAt(LocalDateTime.now());

        return mapToResponse(expenseRepository.save(expense));
    }

    @Override
    public void deleteExpense(Long userId, Long id) {
        Expense expense = getExpenseForUser(userId, id);
        expenseRepository.delete(expense);
    }

    @Override
    public Page<ExpenseResponse> getExpenses(Long userId, int page, int size, String category) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("expenseDate").descending());
        Page<Expense> expenses = (category == null)
                ? expenseRepository.findByUserId(userId, pageable)
                : expenseRepository.findByUserIdAndCategory(userId, category, pageable);
        return expenses.map(this::mapToResponse);
    }

    @Override
    public MonthlyExpenseSummaryResponse getMonthlySummary(Long userId, int month, int year) {
        Double total = expenseRepository.getTotalSpentForMonth(userId, month, year);
        if (total == null) total = 0.0;

        List<CategorySummaryResponse> categories =
                expenseRepository.getCategorySummary(userId, month, year)
                        .stream()
                        .map(r -> new CategorySummaryResponse((String) r[0], (Double) r[1]))
                        .toList();

        return new MonthlyExpenseSummaryResponse(month, year, total, categories);
    }

    // ===========================
    // Helper Methods
    // ===========================
    private Expense getExpenseForUser(Long userId, Long expenseId) {
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        if (!expense.getUserId().equals(userId)) {
            throw new ResourceNotFoundException("Expense not found");
        }
        return expense;
    }

    private ExpenseResponse mapToResponse(Expense expense) {
        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getExpenseDate(),
                expense.getCreatedAt(),
                expense.getUpdatedAt()
        );
    }
}
