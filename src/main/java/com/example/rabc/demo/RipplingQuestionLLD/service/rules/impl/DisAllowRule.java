package com.example.rabc.demo.RipplingQuestionLLD.service.rules.impl;

import java.util.Optional;

import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.ExpenseRuleInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.Violation;

public class DisAllowRule implements ExpenseRuleInterface{
    
    @Override 
    public Optional<Violation> check(Expense e){
        return Optional.of(new Violation("Expense type : "+e.getExpenseType()+" is not allowed"));
    }
}
