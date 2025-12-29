package com.expensetracker.expenseservice.controller;

import com.expensetracker.expenseservice.dto.CategorySummaryResponse;
import com.expensetracker.expenseservice.service.AdminExpenseService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses/admin")
public class AdminExpenseController {

    private final AdminExpenseService adminExpenseService;

    public AdminExpenseController(AdminExpenseService adminExpenseService) {
        this.adminExpenseService = adminExpenseService;
    }

    @GetMapping("/total")
    @PreAuthorize("hasRole('ADMIN')")
    public Double getTotalSpent() {
        return adminExpenseService.getTotalSpent();
    }

    @GetMapping("/by-category")
    @PreAuthorize("hasRole('ADMIN')")
    public List<CategorySummaryResponse> getCategoryWiseSpending() {
        return adminExpenseService.getCategoryWiseSpending();
    }
}
