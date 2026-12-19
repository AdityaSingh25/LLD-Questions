package com.example.rabc.demo.AdapterPattern;

public class StripeAdapter implements PaymentInterface{
    
    StripeSdk stSdk;

    public  StripeAdapter (StripeSdk stSdk){
        this.stSdk = stSdk;
    }
    @Override
    public PaymentResult pay(int amount){
        //String id, String email, Date Date
        StripeCharge sdkResponse = stSdk.createCharge(25, "INR");

        // now convert this StripeCharge to PaymentResult object to use it in the PatmentProcessing
        return new PaymentResult(Integer.parseInt(sdkResponse.id()), true);
    }
}
