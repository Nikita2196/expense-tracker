package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Expense;
import com.example.demo.model.ExpenseCategory;
import com.example.demo.service.ExpenseService;

@RestController
@RequestMapping("/api")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }
    @PostMapping("/categories")
    public ExpenseCategory addCategory(@RequestParam String name) {
        return expenseService.addCategory(name);
    }
    @PostMapping("/expenses")
    public Expense addExpense(@RequestParam String description,
                              @RequestParam double amount,
                              @RequestParam String date,
                              @RequestParam Long categoryId) {

        return expenseService.addExpense(
                description,
                amount,
                LocalDate.parse(date),
                categoryId
        );
    }
    @GetMapping("/expenses")
    public List<Expense> getAll() {
        return expenseService.getAllExpenses();
    }
    @GetMapping("/expenses/category/{id}")
    public List<Expense> byCategory(@PathVariable Long id) {
        return expenseService.getByCategory(id);
    }
    @GetMapping("/expenses/report")
    public List<Expense> report(@RequestParam String start,
                                @RequestParam String end) {

        return expenseService.getReport(
                LocalDate.parse(start),
                LocalDate.parse(end)
        );
    }
    @GetMapping("/expenses/total")
    public double total() {
        return expenseService.getTotalAmount();
    }
}
