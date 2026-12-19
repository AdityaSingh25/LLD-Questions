package com.example.rabc.demo.AdapterPattern;

import java.sql.Date;

public class RazorpaySdk {
    RazorpayResponse makePayment(int paise){
        //here txn id is the String int txnId, String email, Date Date
        return new RazorpayResponse(1,"cosmo@gmail.com",new Date(29));
    }
}
