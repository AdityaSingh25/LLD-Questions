package com.example.rabc.demo.FactoryPattern.AbstractFactory;

public class CoffeeProcessor {
    private final CafeFactory cafeFactory;

    CoffeeProcessor(CafeFactory cafeFactory){
        this.cafeFactory = cafeFactory;
    }

    public void prepareCoffee(){
        CoffeeInterface coffee = cafeFactory.createCoffee();
        CupInterface cup = cafeFactory.createCup();

        coffee.brew();
        System.out.println("Served in " + cup.capacityInMl() + "ml cup");
    }

    public static void main(String[] args){
        new CoffeeProcessor(new CuppucinoFactory()).prepareCoffee();   // 180ml cup
    }                          
}
