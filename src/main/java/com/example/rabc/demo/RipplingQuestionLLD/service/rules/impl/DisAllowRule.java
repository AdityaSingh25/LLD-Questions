package com.example.rabc.demo.RipplingQuestionLLD.service.rules.impl;

import java.util.Optional;

import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.ExpenseRule;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.Violation;

public class DisAllowRule implements ExpenseRule{
    
    @Override 
    public Optional<Violation> check(Expense e){
        return Optional.of(new Violation("This rule is not applicable"));
    }
}
