package com.example.rabc.demo.RipplingQuestionLLD.registry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.rabc.demo.RipplingQuestionLLD.enums.ExpenseType;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.ExpenseRuleInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.TripRulesInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.impl.DisAllowRule;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.impl.MaxAmountRule;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.impl.TripTotalExpenseRule;

public class RuleRegistry {
    public static Map<ExpenseType, List<ExpenseRuleInterface>> getRegistry() {
        Map<ExpenseType, List<ExpenseRuleInterface>> registry = new HashMap<>();

        registry.put(ExpenseType.AIRFARE, List.of(new DisAllowRule()));
        registry.put(ExpenseType.ENTERTAINMENT, List.of(new DisAllowRule()));
        registry.put(ExpenseType.RESTURANT, List.of(new MaxAmountRule(75.0)));

        return registry;
    }

    public static List<ExpenseRuleInterface> getAllExpenseRuleRegistry(){
        return List.of(new MaxAmountRule(200.0));
    }

    public static List<TripRulesInterface> getAllTripRuleRegistry(){
        return List.of(new TripTotalExpenseRule(1000.00));
    }
}
