package com.example.rabc.demo.PrototypePattern.BadApproach;

import java.util.ArrayList;
import java.util.List;

public class CopyConstructor {
    int age;
    String name;
    List<Integer> list;

    public CopyConstructor(int age , String name){
        this.age = age;
        this.name = name;
        this.list = new ArrayList<>(List.of(1, 2, 3));
    }

    public CopyConstructor(CopyConstructor cc){
        this.age = cc.age;
        this.name = cc.name;
        this.list = cc.list; // for the deep copy: this.list = new ArrayList<>(cc.list);
    }

    public void display(){
        System.out.println("Age : "+this.age);
        System.out.println("Name : "+this.name);
        System.out.println("List : "+this.list);
    }
    public static void main(String[] args){
        CopyConstructor a = new CopyConstructor(10, "Adi");
        a.display();

        CopyConstructor b = new CopyConstructor(a);
        b.display();

        b.list.add(4);
        a.display();
        b.display();
    }
}
