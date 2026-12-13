package com.example.rabc.demo.PrototypePattern.BadApproach;

import java.util.List;

public class PrototypePatternNotGood extends CopyConstructor{
    private String childField1;
    private String childField2;

    public PrototypePatternNotGood(String childField1, String childField2, int age, String name, List<Integer> list){
        super(age, name);
        this.childField1 = childField1;
        this.childField2 = childField2;
    }

    // copy constructor
    public PrototypePatternNotGood(PrototypePatternNotGood pp){
        super(pp);
        this.childField1 = pp.childField1;
        this.childField2 = pp.childField2;
    }
    
}
