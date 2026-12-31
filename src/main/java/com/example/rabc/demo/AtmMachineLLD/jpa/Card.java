package com.example.rabc.demo.AtmMachineLLD.jpa;

import lombok.Data;

@Data
public class Card {
    private String cardNumber;
    private int pin;
    private String accountNumber;

    public Card(String cardNumber, int pin, String accointNumber) {
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.accountNumber = accointNumber;
    }

    
}
