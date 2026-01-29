package com.example.demo.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Income;

@Repository
public interface IncomeRepo extends JpaRepository<Income, Long> {
    @Query("select coalesce(sum(i.amount), 0) from Income i")
    Double sumAll();
}
