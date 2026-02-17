package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Expense;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Long>
{
   List<Expense> findByCategoryId(Long categoryId);
   List<Expense> findByDateBetween(LocalDate start,LocalDate end);
}
