package com.example.rabc.demo.RepositoryPattern;

import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository{
    
    private InMemoryDb db;

    public UserRepositoryImpl(InMemoryDb db){
        this.db = db;
    }

    @Override
    public List<String> findUserByLimit(int limit, int offset){
        List<String> allUsers = db.getUsers();
        int start = offset;
        int end = Math.min(start + limit, allUsers.size());

        // return allUsers.subList(start, end);

        List<String> result = new ArrayList<>();
        for(int i = start; i<end;i++){
            result.add(allUsers.get(i));
        }
        return result;

    //      using stream
    //      return allUsers.stream()
    //         .skip(offset)
    //         .limit(limit)
    //         .toList();

    }
}
