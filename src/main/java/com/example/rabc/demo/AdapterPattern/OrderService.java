package com.example.rabc.demo.AdapterPattern;

public class OrderService {
    PaymentInterface pi;

    public OrderService(PaymentInterface pi){
        this.pi = pi;
    }

    public void checkout(int paise){
        PaymentResult paymentResult = pi.pay(paise);
        System.out.println("Txn: " + paymentResult.txnId() + " result : "+paymentResult.success()); // txnId will always be am int
    }

    public static void main(String[] args){
        new OrderService(new RazorpayAdapter(new RazorpaySdk())).checkout(2000);
    }
}
