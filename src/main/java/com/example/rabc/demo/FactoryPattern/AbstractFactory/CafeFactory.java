package com.example.rabc.demo.FactoryPattern.AbstractFactory;

public interface CafeFactory {
    CoffeeInterface createCoffee();
    CupInterface createCup();
}
