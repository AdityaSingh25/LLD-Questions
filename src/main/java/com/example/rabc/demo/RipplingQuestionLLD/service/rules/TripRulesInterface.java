package com.example.rabc.demo.RipplingQuestionLLD.service.rules;
import com.example.rabc.demo.RipplingQuestionLLD.models.Expense;
import java.util.*;
import java.util.Optional;

public interface TripRulesInterface {
    Optional<Violation> check(List<Expense> expenses, int tripId);
}
