package com.example.rabc.demo.AdapterPattern.Better;

public class CoffeeProcessor {

    public void prepareCoffee(String whichCoffee){
        CoffeeFactory coffeeFactory = new CoffeeFactory();
        
        CoffeeInterface coffee = coffeeFactory.getCoffee("Cappacino");
    }

}
