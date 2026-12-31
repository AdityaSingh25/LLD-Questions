package com.example.rabc.demo.AtmMachineLLD.atmInventory;

import java.util.HashMap;
import java.util.Map;
import com.example.rabc.demo.AtmMachineLLD.enums.CashType;

public class AtmInventory {
    private Map<CashType, Integer> cashInventory;

    AtmInventory() {
        cashInventory = new HashMap<>();
        initializeInventory();
    }

    private void initializeInventory() {
        cashInventory.put(CashType.NOTE_2000, 100);
        cashInventory.put(CashType.NOTE_500, 100);
        cashInventory.put(CashType.NOTE_100, 100);
        cashInventory.put(CashType.NOTE_20, 100);
        cashInventory.put(CashType.NOTE_10, 100);
    }

    public int getTotalCash() {
        int amount = 0;
        for(Map.Entry<CashType, Integer> inventory : cashInventory.entrySet()){
            amount +=  inventory.getKey().value * inventory.getValue();
        }

        return amount;
    }

    public boolean hasSufficientCash(int amount) {
        return getTotalCash() >= amount;
    }

    // Dispense cash for a withdrawal
    public Map<CashType, Integer> dispenseCash(int amount) {
        if (!hasSufficientCash(amount)) {
            return null;
        }
        Map<CashType, Integer> dispensedCash = new HashMap<>();
        int remainingAmount = amount;
        // Dispense from largest denomination to smallest
        for (CashType cashType : CashType.values()) {
            int count = Math.min(
                    remainingAmount / cashType.value, cashInventory.get(cashType));
            if (count > 0) {
                dispensedCash.put(cashType, count);
                remainingAmount = remainingAmount - count * cashType.value;
                cashInventory.put(cashType, cashInventory.get(cashType) - count);
            }
        }
        // If we couldn't make exact change
        if (remainingAmount > 0) {
            // Rollback the transaction
            for (Map.Entry<CashType, Integer> entry : dispensedCash.entrySet()) {
                cashInventory.put(entry.getKey(),
                        cashInventory.get(entry.getKey()) + entry.getValue());
            }
            return null;
        }
        return dispensedCash;
    }

    // Add cash to inventory (for maintenance/refill)
    public void addCash(CashType cashType, int count) {
       cashInventory.put(cashType, cashInventory.get(cashType)+count);
    }
}
