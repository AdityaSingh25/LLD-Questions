package com.example.rabc.demo.PracticeRepoAndIterator;

import java.util.List;

public class UserService {

    private IteratorInterface<List<String>> userIterator;

    UserService(IteratorInterface<List<String>> userIterator){
        this.userIterator = userIterator;
    }
    
    public void getUsers(){
        while(userIterator.hasNext()){
            List<String> users = userIterator.next();
            System.out.println(users);
        }
    }
}
