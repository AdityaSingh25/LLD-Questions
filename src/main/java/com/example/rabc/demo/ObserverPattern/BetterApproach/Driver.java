package com.example.rabc.demo.ObserverPattern.BetterApproach;

import com.example.rabc.demo.ObserverPattern.BetterApproach.Notification.impl.EmailNotification;
import com.example.rabc.demo.ObserverPattern.BetterApproach.Notification.impl.PushNotification;
import com.example.rabc.demo.ObserverPattern.BetterApproach.Subscriber.impl.User;
import com.example.rabc.demo.ObserverPattern.BetterApproach.Youtube.impl.YoutubeChannelImpl;

public class Driver {
    public  static void main(String[] agrs){
        YoutubeChannelImpl ytChannel = new YoutubeChannelImpl();

        User u1 = new User("Aditya");
        u1.addChannel(new EmailNotification());
        u1.addChannel(new PushNotification());

        User u2 = new User("Cosmo");
        u2.addChannel(new EmailNotification());

        ytChannel.addSubscriber(u1);
        ytChannel.addSubscriber(u2);

        ytChannel.uploadVideo("New Videoooo!!");
    }
}
