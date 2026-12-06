package com.example.rabc.demo.RipplingQuestionLLD.service.rules.impl;

import java.util.Optional;

import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.ExpenseRuleInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.Violation;

public class MaxAmountRule implements ExpenseRuleInterface{
    
    private Double maxAmount;

    public MaxAmountRule(Double maxAmount){
        this.maxAmount = maxAmount;
    }

    @Override
    public Optional<Violation> check(Expense e){

        if(e.getAmount()>maxAmount){
            return Optional.of(new Violation("Amount exceeds the max amount set : "+ maxAmount + " so its not allowed"));
        }
        return Optional.empty();
    }
}
