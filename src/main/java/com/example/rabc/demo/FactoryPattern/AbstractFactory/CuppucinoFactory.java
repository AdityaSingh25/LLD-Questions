package com.example.rabc.demo.FactoryPattern.AbstractFactory;

public class CuppucinoFactory implements CafeFactory {

    @Override
    public CoffeeInterface createCoffee() {
        return new Cappucino();
    }

    @Override
    public CupInterface createCup() {
        return new CappucinoCup();
    }
}
