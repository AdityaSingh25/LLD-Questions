package com.example.rabc.demo.StateDesignPattern;

public class RedState implements TrafficLightStateInterface{

    @Override
    public void next(TrafficLight tf){
        System.out.println("Color of the traffic is Red, please Stop!");
        tf.setState(new GreenState());
    }

    @Override
    public String getColor(){
        return "RED";
    }
}
