package com.example.rabc.demo.FactoryPattern.AbstractFactory;

public class CoffeeFactory {

    public CoffeeInterface getCoffee(String whichCoffee) {
        CoffeeInterface coffee;
        if (whichCoffee == "Cappucino") {
            coffee = new Cappucino();
        } else if (whichCoffee == "Espresso") {
            coffee = new Espresso();
        } else {
            throw new IllegalArgumentException();
        }
        return coffee;
    }
}
