package com.example.rabc.demo.IteratorPattern;

import com.example.rabc.demo.RepositoryPattern.InMemoryDb;
import com.example.rabc.demo.RepositoryPattern.UserRepository;
import com.example.rabc.demo.RepositoryPattern.UserRepositoryImpl;

public class Driver {
    public static void main(String[] args){

        InMemoryDb db= new InMemoryDb();
        db.seed();

        UserRepository userRepository = new UserRepositoryImpl(db);

        UserIterator iterator = new UserIterator(userRepository, 12);

        UserService userService = new UserService(iterator);

        userService.getAllUsers();
    }
}
