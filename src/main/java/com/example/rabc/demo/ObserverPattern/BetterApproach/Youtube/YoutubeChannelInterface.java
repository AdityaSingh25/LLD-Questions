package com.example.rabc.demo.ObserverPattern.BetterApproach.Youtube;

import com.example.rabc.demo.ObserverPattern.BetterApproach.Subscriber.SubscriberInterface;

public interface YoutubeChannelInterface {
    void addSubscriber(SubscriberInterface subscriber);

    void removeSubscriber(SubscriberInterface subscriber);

    void notifySubscriber();
}
