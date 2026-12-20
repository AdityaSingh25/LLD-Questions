package com.example.rabc.demo.StateDesignPattern;

public class YellowState implements TrafficLightStateInterface{
    


    @Override
    public void next(TrafficLight tf){
        System.out.println("Color of the traffic is Yellow, Slow down!");
        tf.setState(new RedState());
    }

    @Override
    public String getColor(){
        return "YELLOW";
    }
}
