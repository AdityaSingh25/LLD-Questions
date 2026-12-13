package com.example.rabc.demo.PrototypePattern.GoodApproach;

public class Main {
    public static void main(String[] args){
        PremiumEmail pe = new PremiumEmail("Adi", "Comso", "Greething", "Hi Cosmo", "", "");

        PremiumEmail pe2 = pe.copy();
    }
}
