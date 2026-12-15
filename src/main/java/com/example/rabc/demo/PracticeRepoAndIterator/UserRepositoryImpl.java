package com.example.rabc.demo.PracticeRepoAndIterator;

import java.util.List;

public class UserRepositoryImpl implements UserRepositoryInterface {

    InMemoryDb db;

    UserRepositoryImpl(InMemoryDb db) {
        this.db = db;
       
    }

    

    @Override
    public List<String> getUsers(int limit , int offset) {
         List<String> users = db.getUser();
        return users.stream()
                .skip(offset)
                .limit(limit)
                .toList();
    }
}
