package com.example.rabc.demo.StateDesignPattern;

public class Driver {
    public static void main(String[] args){
        TrafficLight tf = new TrafficLight(new RedState());
        System.out.println("Traffic lights on!!!");
        tf.next();
        tf.next();
        tf.next();
        tf.next();
    }
}
