package com.example.rabc.demo.BuilderPattern;

public class User {
    
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String password; 

    private User(String firstName, String lastName, int age, String email, String password){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.password = password;
    }

    
    static class Builder{

    }
}
