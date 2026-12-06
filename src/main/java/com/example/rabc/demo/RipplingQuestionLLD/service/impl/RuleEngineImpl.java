package com.example.rabc.demo.RipplingQuestionLLD.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.rabc.demo.RipplingQuestionLLD.enums.ExpenseType;
import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;
import com.example.rabc.demo.RipplingQuestionLLD.service.RuleEngine;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.ExpenseRuleInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.TripRulesInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.Violation;

@Service 
public class RuleEngineImpl implements RuleEngine {

    @Override
    public List<Violation> evaluate(
            List<Expense> expenses,
            Map<ExpenseType, List<ExpenseRuleInterface>> registry,
            List<ExpenseRuleInterface> allExpenseRules,
            List<TripRulesInterface> tripRulesRegistry) {
        ArrayList<Violation> violations = new ArrayList<>();

        // lets check the rules of the expense against each expense.
        for (Expense expense : expenses) {

            // get all the rules for the expense 1 against its expense type.
            // and if no rules found then return empty list.
            List<ExpenseRuleInterface> rules = registry.getOrDefault(expense.getExpenseType(), List.of());

            checkExpenseAgainstRules(expense, rules, violations);
            checkExpenseAgainstRules(expense, allExpenseRules, violations);

            // check all the expenses against all the trip rules
            for (TripRulesInterface rule : tripRulesRegistry) {
                Optional<Violation> violation = rule.check(expenses);
                if (violation.isPresent()) {
                    violations.add(violation.get());
                }
            }
        }

        return violations;
    }

    private void checkExpenseAgainstRules(Expense expense, List<ExpenseRuleInterface> rules,
            List<Violation> violations) {
        for (ExpenseRuleInterface rule : rules) {
            Optional<Violation> violation = rule.check(expense);
            if (violation.isPresent()) {
                violations.add(violation.get());
            }
        }
    }
}
