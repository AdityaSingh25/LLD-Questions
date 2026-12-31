package com.example.rabc.demo.AtmMachineLLD.enums;

public enum CashType {
    NOTE_2000(2000),
    NOTE_500(500),
    NOTE_100(100),
    NOTE_20(20),
    NOTE_10(10);

    public final int value;

    CashType(int value){
        this.value = value;
    }
}
