package com.example.rabc.demo.StateDesignPattern;

public interface TrafficLightStateInterface {
    void next(TrafficLight tf);
    String getColor();
}
