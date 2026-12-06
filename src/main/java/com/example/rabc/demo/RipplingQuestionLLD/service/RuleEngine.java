package com.example.rabc.demo.RipplingQuestionLLD.service;

import java.util.List;
import java.util.Map;

import com.example.rabc.demo.RipplingQuestionLLD.enums.ExpenseType;
import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.ExpenseRuleInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.TripRulesInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.Violation;

public interface RuleEngine {
    List<Violation> evaluate(
        List<Expense> expenses,
        Map<ExpenseType, List<ExpenseRuleInterface>> registry,
        List<ExpenseRuleInterface> allExpenseRules,
        List<TripRulesInterface> tripRulesRegistry
    );
}
