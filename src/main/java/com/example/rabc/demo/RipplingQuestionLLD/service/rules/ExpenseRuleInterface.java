package com.example.rabc.demo.RipplingQuestionLLD.service.rules;

import java.util.Optional;

import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;

public interface ExpenseRuleInterface {
    Optional<Violation> check(Expense e); // as if the expense satisfies the rule, then no need to throw the violation
}
