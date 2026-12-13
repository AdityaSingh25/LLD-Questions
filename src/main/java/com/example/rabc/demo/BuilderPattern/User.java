package com.example.rabc.demo.BuilderPattern;

public class User {

    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String password;

    // private User(String firstName, String lastName, int age, String email, String password) {
    //     this.firstName = firstName;
    //     this.lastName = lastName;
    //     this.age = age;
    //     this.email = email;
    //     this.password = password;
    // }

    private User(Builder b) {
        this.firstName = b.firstName;
        this.lastName = b.lastName;
        this.email = b.email;
        this.password = b.password;
        this.age = b.age;
    }

    public String getName(){
        return this.firstName;
    }

    public static class Builder {

        private String firstName;
        private String lastName;
        private int age;
        private String email;
        private String password;

        Builder(){};
        
        Builder firstName(String firstName) {
            if (firstName == null || firstName == "") {
                throw new IllegalArgumentException();
            }
            this.firstName = firstName;
            return this;
        }

        Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        Builder age(int age) {
            this.age = age;
            return this;
        }

        Builder email(String email) {
            this.email = email;
            return this;
        }

        Builder password(String password) {
            this.password = password;
            return this;
        }

        // function which actually retuns the User obj passing this builder object which has the data
        User build() {
            return new User(this);
        }
    }
}
