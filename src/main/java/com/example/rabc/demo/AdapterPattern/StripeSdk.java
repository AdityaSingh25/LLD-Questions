package com.example.rabc.demo.AdapterPattern;

import java.sql.Date;

public class StripeSdk {
    StripeCharge createCharge(long amount, String currency) {
        // here id is string.
        return new StripeCharge("001","abc@gmail.com", new Date(25));
    }
}
