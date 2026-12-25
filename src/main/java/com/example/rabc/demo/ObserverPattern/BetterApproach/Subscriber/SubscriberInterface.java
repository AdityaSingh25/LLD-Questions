package com.example.rabc.demo.ObserverPattern.BetterApproach.Subscriber;

public interface SubscriberInterface {
    void update(String video); // This is the method the observer will use to get updated with the new video
}
