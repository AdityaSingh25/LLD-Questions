package com.example.rabc.demo.StateDesignPattern;

public class GreenState implements TrafficLightStateInterface{
    
    @Override
    public void next(TrafficLight tf){
        System.out.println("Color of the traffic is Green, Go Go Go!");
        tf.setState(new YellowState());
    }

    @Override
    public String getColor(){
        return "GREEN";
    }
}
