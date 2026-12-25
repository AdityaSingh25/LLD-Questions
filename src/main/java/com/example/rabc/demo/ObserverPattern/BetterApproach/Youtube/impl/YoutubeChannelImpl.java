package com.example.rabc.demo.ObserverPattern.BetterApproach.Youtube.impl;

import java.util.ArrayList;
import java.util.List;

import com.example.rabc.demo.ObserverPattern.BetterApproach.Subscriber.SubscriberInterface;
import com.example.rabc.demo.ObserverPattern.BetterApproach.Youtube.YoutubeChannelInterface;

public class YoutubeChannelImpl implements YoutubeChannelInterface {

    private List<SubscriberInterface> subscribers = new ArrayList<>();
    private String video;

    public void addSubscriber(SubscriberInterface subscriber) {
        subscribers.add(subscriber);
    }

    public void removeSubscriber(SubscriberInterface subscriber) {
        subscribers.remove(subscriber);
    }

    public void uploadVideo(String video) {
        this.video = video;
        notifySubscriber();
    }

    public void notifySubscriber() {
        for (SubscriberInterface sub : subscribers) {
            System.out.println("Notifying users ...");
            sub.update(video);
        }
    }
}
