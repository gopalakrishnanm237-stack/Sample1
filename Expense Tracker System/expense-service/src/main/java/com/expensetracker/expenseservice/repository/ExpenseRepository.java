package com.expensetracker.expenseservice.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.expensetracker.expenseservice.entity.Expense;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    Page<Expense> findByUserId(Long userId, Pageable pageable);

    Page<Expense> findByUserIdAndCategory(
            Long userId,
            String category,
            Pageable pageable
    );

    @Query("""
        SELECT SUM(e.amount)
        FROM Expense e
        WHERE e.userId = :userId
          AND MONTH(e.expenseDate) = :month
          AND YEAR(e.expenseDate) = :year
    """)
    Double getTotalSpentForMonth(Long userId, int month, int year);

    @Query("""
        SELECT e.category, SUM(e.amount)
        FROM Expense e
        WHERE e.userId = :userId
          AND MONTH(e.expenseDate) = :month
          AND YEAR(e.expenseDate) = :year
        GROUP BY e.category
    """)
    List<Object[]> getCategorySummary(Long userId, int month, int year);

    @Query("SELECT SUM(e.amount) FROM Expense e")
    Double getTotalSpent();

    // 🔹 ADMIN: category-wise spending
    @Query("SELECT e.category, SUM(e.amount) FROM Expense e GROUP BY e.category")
    List<Object[]> getTotalSpentByCategory();
}


