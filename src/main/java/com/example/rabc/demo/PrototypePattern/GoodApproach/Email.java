package com.example.rabc.demo.PrototypePattern.GoodApproach;

import lombok.Data;

@Data 
public class Email implements Copyable<Email>{
    String sender;
    String receiver;
    String subject;
    private String body;

    public Email(String sender, String receiver, String subject, String body){
        this.sender = sender;
        this.receiver = receiver;
        this.subject = subject;
        this.body = body;
    }

    // copy constructor
    public Email(Email email){
        this.sender = email.sender;
        this.receiver = email.receiver;
        this.body = email.body;
        this.subject = email.subject;
    }

    @Override 
    public Email copy(){
        return new Email(this);
    }
}
