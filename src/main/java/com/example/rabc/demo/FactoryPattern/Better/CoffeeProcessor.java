package com.example.rabc.demo.FactoryPattern.Better;

public class CoffeeProcessor {

    public void prepareCoffee(String whichCoffee){
        CoffeeFactory coffeeFactory = new CoffeeFactory();
        
        CoffeeInterface coffee = coffeeFactory.getCoffee("Cappacino");
    }

}
