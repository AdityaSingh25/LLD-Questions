package com.example.rabc.demo.IteratorPattern;

import java.util.List;

public class UserService {
    private final Iterator<List<String>> userIterator;

    UserService(Iterator<List<String>> userIterator){
        this.userIterator = userIterator;
    }

    public void getAllUsers(){
        while(userIterator.hasNext()){
            List<String> users = userIterator.next();
            System.out.println(users);
        }
    }
}
