package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.example.demo.model.Expense;
import com.example.demo.model.ExpenseCategory;
import com.example.demo.repository.ExpenseCategoryRepository;
import com.example.demo.repository.ExpenseRepository;

@Service
public class ExpenseService
{
    private final ExpenseRepository expenseRepo;
    private final ExpenseCategoryRepository categoryRepo;
    
    public ExpenseService(ExpenseRepository expenseRepo,ExpenseCategoryRepository categoryRepo)
    {
    	this.expenseRepo=expenseRepo;
    	this.categoryRepo=categoryRepo;
    }
    public ExpenseCategory addCategory(String name)
    {
    	return categoryRepo.save(new ExpenseCategory(name));
    }
    public Expense addExpense(String description,double amount,LocalDate date,Long categoryId)
    {
       ExpenseCategory category=categoryRepo.findById(categoryId).orElseThrow(()-> new RuntimeException("Category not found"));
       Expense expense=new Expense(description,amount,date,category);
       return expenseRepo.save(expense);
    }
    public List<Expense>getAllExpenses()
    {
    	return expenseRepo.findAll();
    }
    public List<Expense> getByCategory(Long categoryId)
    {
    	return expenseRepo.findByCategoryId(categoryId);
    }
    public List<Expense> getReport(LocalDate start,LocalDate end)
    {
    	return expenseRepo.findByDateBetween(start, end);
    }
    
    public double getTotalAmount()
    {
    	return expenseRepo.findAll().stream().mapToDouble(Expense::getAmount).sum();
    }
    public List<ExpenseCategory> getAllCategories() {
        return categoryRepo.findAll();
    }

}
