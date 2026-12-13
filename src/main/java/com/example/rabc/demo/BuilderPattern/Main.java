package com.example.rabc.demo.BuilderPattern;

import com.example.rabc.demo.BuilderPattern.User.Builder;

public class Main {
    public static void main(String[] agrs) {

        try {
            Builder b = new Builder();

            User u = b.age(12)
                    .firstName("Aditya")
                    .lastName("Singh")
                    .email("abc@gmail.com")
                    .password("123456")
                    .build();
            System.out.println(u.getName());
        } catch (Exception e) {
            System.out.println("Exception : " + e);
        }
    }
}
