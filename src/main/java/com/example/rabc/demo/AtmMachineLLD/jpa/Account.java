package com.example.rabc.demo.AtmMachineLLD.jpa;

import lombok.Data;

@Data
public class Account {
    private String accountNumber;
    private double balance;

    Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public boolean withdraw(double amount) {
        if (amount < balance) {
            balance = balance - amount;
            return true;
        }
        return false;
    }

    public boolean deposite(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        return true;
    }
}
