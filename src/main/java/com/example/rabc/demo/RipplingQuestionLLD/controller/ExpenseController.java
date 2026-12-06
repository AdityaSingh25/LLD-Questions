package com.example.rabc.demo.RipplingQuestionLLD.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;
import com.example.rabc.demo.RipplingQuestionLLD.service.impl.RuleEngineImpl;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.Violation;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

import com.example.rabc.demo.RipplingQuestionLLD.registry.RuleRegistry;

@RestController 
public class ExpenseController {
    
    @Autowired 
    RuleEngineImpl ruleEngine;

    @PostMapping(path = "/api/vi/getExpenseViolations")
    public List<Violation> getViolation(@Valid @RequestBody List<Expense> expenses){
        return ruleEngine.evaluate(expenses, RuleRegistry.getRegistry(), RuleRegistry.getAllExpenseRuleRegistry(), RuleRegistry.getAllTripRuleRegistry());
    }
}
