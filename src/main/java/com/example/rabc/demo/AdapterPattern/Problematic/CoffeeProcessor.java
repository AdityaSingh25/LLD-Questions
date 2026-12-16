package com.example.rabc.demo.AdapterPattern.Problematic;

public class CoffeeProcessor {

    public CoffeeInterface prepareCoffee(String whichCoffee) throws Exception {
        CoffeeInterface coffee;
        if (whichCoffee == "Cappucino") {
            coffee = new Cappucino();
        } else if (whichCoffee == "Espresso") {
            coffee = new Espresso();
        } else {
            throw new Exception();
        }
        return coffee;
    }

}
