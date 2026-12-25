package com.example.rabc.demo.ObserverPattern.BetterApproach.Subscriber.impl;

import java.util.ArrayList;
import java.util.List;

import com.example.rabc.demo.ObserverPattern.BetterApproach.Notification.NotigicationChannelInterface;
import com.example.rabc.demo.ObserverPattern.BetterApproach.Subscriber.SubscriberInterface;

public class User implements SubscriberInterface {
    private String name;
    private final List<NotigicationChannelInterface> channels = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public void addChannel(NotigicationChannelInterface c) {channels.add(c);}
    public void removeChannel(NotigicationChannelInterface c) {channels.remove(c);}

    @Override
    public void update(String video){
        for(NotigicationChannelInterface channel : channels){
            channel.send("Hi " + name +" new video: " + video);
        }
    }

}
