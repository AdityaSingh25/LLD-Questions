package com.example.rabc.demo.AdapterPattern;

public class RazorpayAdapter implements PaymentInterface{
    
    RazorpaySdk rpsdk;

    public RazorpayAdapter(RazorpaySdk rpsdk){
        this.rpsdk = rpsdk;
    }

    @Override
    public PaymentResult pay(int amount){
        RazorpayResponse sdkResponse = rpsdk.makePayment(amount);
        // now convert RazorPay response to the PaymentResult which is actually we want in the PaymentProcessor
        return new PaymentResult(sdkResponse.txnId(),true);
    }
}