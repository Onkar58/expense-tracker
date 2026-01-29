package com.example.demo.repos;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Expense;

@Repository
public interface ExpenseRepo extends JpaRepository<Expense, Long> {
    @Query("select coalesce(sum(e.amount), 0) from Expense e")
    Double sumAll();

    @Query("""
                select coalesce(sum(e.amount), 0)
                from Expense e
                where e.createdAt >= :start and e.createdAt < :end
            """)
    Double sumBetween(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);
}
