package com.example.rabc.demo.PracticeRepoAndIterator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InMemoryDb {
    private List<String> users = new ArrayList<>();
    
    public void seed(){
        for(int i = 0 ; i<33; i++){
            users.add("user "+(int)(i+1));
        }
    }

    public List<String> getUser(){
        return Collections.unmodifiableList(users);
    }
}
