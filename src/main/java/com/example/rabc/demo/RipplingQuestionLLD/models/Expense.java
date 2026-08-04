package com.example.rabc.demo.RipplingQuestionLLD.models;

import com.example.rabc.demo.RipplingQuestionLLD.enums.ExpenseType;

import lombok.Data;
import lombok.RequiredArgsConstructor;
 
@RequiredArgsConstructor
@Data // we will get only getters as fields are private
public class Expense {

    private final String expenseId;
    private final String tripId;
    private final Double amount;
    private final ExpenseType expenseType;

}
