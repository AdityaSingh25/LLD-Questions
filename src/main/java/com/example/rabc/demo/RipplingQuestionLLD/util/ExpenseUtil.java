package com.example.rabc.demo.RipplingQuestionLLD.util;

import java.util.List;
import java.util.Objects;

import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;

public class ExpenseUtil {

    private ExpenseUtil() {}

    public static boolean areAllExpensesOfSameTrip(List<Expense> expenses){
        if(expenses.isEmpty()){
            return true;
        }

        //return expenses.stream().allMatch(expense -> expense.getTripId().equals(expenses.getFirst().getTripId()));

        String firstTripId = expenses.getFirst().getTripId();
        return expenses.stream().allMatch(expense -> Objects.equals(expense.getTripId(), firstTripId));
    }
}
