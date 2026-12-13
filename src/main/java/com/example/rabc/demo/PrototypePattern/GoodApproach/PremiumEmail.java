package com.example.rabc.demo.PrototypePattern.GoodApproach;

public class PremiumEmail extends Email{
    private String cc;
    private String bcc;

    public PremiumEmail(String cc, String bcc, String sender, String receiver, String subject, String body){
        super(receiver, sender, subject, body);
        this.cc = cc;
        this.bcc = bcc;
    }

    public PremiumEmail(PremiumEmail email){
        super(email);
        this.cc = email.cc;
        this.bcc = email.bcc;
    }

    @Override 
    public PremiumEmail copy(){
        return new PremiumEmail(this);
    }   
}
