package com.example.rabc.demo.RipplingQuestionLLD.service.rules.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.TripRulesInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.Violation;
import com.example.rabc.demo.RipplingQuestionLLD.util.ExpenseUtil;

public class TripTotalExpenseRule implements TripRulesInterface{
    
    private final double maxAmount;

    public TripTotalExpenseRule(double maxAmount){
        this.maxAmount = maxAmount;
    }

    @Override 
    public Optional<Violation> check(List<Expense> expenses, int tripId){

        if(!ExpenseUtil.areAllExpensesOfSameTrip(expenses)){
            return Optional.of(new Violation("expenses are of not the same trips!"));
        }

        List<Double> amount = expenses.stream()
            .map(expense -> expense.getAmount())
            .collect(Collectors.toList());
        double totalAmount = 0;

        for(double d : amount){
            totalAmount = totalAmount+d;
        }

        if(totalAmount>maxAmount){
            return Optional.of(new Violation("amount is grater than the max amount"));
        }

        return Optional.empty();
    }
}
