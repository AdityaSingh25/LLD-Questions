package com.example.rabc.demo.RipplingQuestionLLD.service.rules;

import lombok.Data;

@Data 
public class Violation {
    private String message;

    public Violation(String message) {
        this.message = message;
    }
    // // you can use a constructor directly no need to create a new function which
    // is doinf constructor things
    // public static Violation of(String message){
    // return new Violation();
    // }
}
