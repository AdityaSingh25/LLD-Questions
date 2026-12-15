package com.example.rabc.demo.PracticeRepoAndIterator;

import java.util.List;

public class Driver {
    public static void main(String[] args){

        InMemoryDb db = new InMemoryDb();
        db.seed();
        UserRepositoryInterface userRepository = new UserRepositoryImpl(db);
        IteratorInterface<List<String>> userIterator = new UserIterator(userRepository, 10);
        UserService userService = new UserService(userIterator);
        userService.getUsers();
    }
}
