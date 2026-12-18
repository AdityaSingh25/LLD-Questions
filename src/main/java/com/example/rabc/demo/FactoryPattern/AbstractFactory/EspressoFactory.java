package com.example.rabc.demo.FactoryPattern.AbstractFactory;

public class EspressoFactory implements CafeFactory{
    
    @Override
    public CoffeeInterface createCoffee(){
        return new Espresso();
    }

    @Override
    public CupInterface createCup(){
        return new EspressoCup();
    }
}
