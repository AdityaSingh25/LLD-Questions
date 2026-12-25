package com.example.rabc.demo.ObserverPattern.BetterApproach.Notification.impl;

import com.example.rabc.demo.ObserverPattern.BetterApproach.Notification.NotigicationChannelInterface;

public class PushNotification implements NotigicationChannelInterface{

    @Override
    public void send(String message){
       System.out.println("Through push: "+ message);
    }
}
