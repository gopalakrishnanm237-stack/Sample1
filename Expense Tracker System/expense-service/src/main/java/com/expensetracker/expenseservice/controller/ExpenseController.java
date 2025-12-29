package com.expensetracker.expenseservice.controller;

import com.expensetracker.expenseservice.dto.*;
import com.expensetracker.expenseservice.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(
            @Valid @RequestBody CreateExpenseRequest request
    ) {
        Long userId = getCurrentUserId();
        return new ResponseEntity<>(
                expenseService.createExpense(userId, request),
                HttpStatus.CREATED
        );
    }


    @GetMapping
    public ResponseEntity<Page<ExpenseResponse>> getExpenses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String category
    ) {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(expenseService.getExpenses(userId, page, size, category));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseById(
            @PathVariable Long id
    ) {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(expenseService.getExpenseById(userId, id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody CreateExpenseRequest request
    ) {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(expenseService.updateExpense(userId, id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(
            @PathVariable Long id
    ) {
        Long userId = getCurrentUserId();
        expenseService.deleteExpense(userId, id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/admin/health")
    public ResponseEntity<String> adminOnly() {
        return ResponseEntity.ok("ADMIN ACCESS GRANTED");
    }


    @GetMapping("/summary")
    public ResponseEntity<MonthlyExpenseSummaryResponse> getMonthlySummary(
            @RequestParam int month,
            @RequestParam int year
    ) {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(expenseService.getMonthlySummary(userId, month, year));
    }
    private Long getCurrentUserId() {
        var auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || auth.getPrincipal() == null) {
            throw new RuntimeException("Unauthorized");
        }

        if (!(auth.getPrincipal() instanceof Long userId)) {
            throw new RuntimeException("Invalid authentication principal");
        }

        return userId;
    }

}
