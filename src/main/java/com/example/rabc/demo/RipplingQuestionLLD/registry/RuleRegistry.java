package com.example.rabc.demo.RipplingQuestionLLD.registry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.rabc.demo.RipplingQuestionLLD.enums.ExpenseType;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.ExpenseRuleInterface;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.impl.DisAllowRule;
import com.example.rabc.demo.RipplingQuestionLLD.service.rules.impl.MaxAmountRule;

public class RuleRegistry {
    public static void getRegistry() {
        Map<ExpenseType, List<ExpenseRuleInterface>> registry = new HashMap<>();

        registry.put(ExpenseType.AIRFARE, List.of(new DisAllowRule()));
        registry.put(ExpenseType.ENTERTAINMENT, List.of(new DisAllowRule()));
        registry.put(ExpenseType.RESTURANT, List.of(new MaxAmountRule(75.0)));
        
    }
}
