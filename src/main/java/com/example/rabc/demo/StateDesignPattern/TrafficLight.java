package com.example.rabc.demo.StateDesignPattern;


// this represents the traffic light pole itself
public class TrafficLight {

    TrafficLightStateInterface trafficState;

    // constructor
    TrafficLight(TrafficLightStateInterface trafficState){
        this.trafficState = new RedState();
    }

    public void setState(TrafficLightStateInterface tf){
        this.trafficState = tf;
    }

    public void next(){
        trafficState.next(this);
    }
}
