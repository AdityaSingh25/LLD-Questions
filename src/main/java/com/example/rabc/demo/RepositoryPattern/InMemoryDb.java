package com.example.rabc.demo.RepositoryPattern;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InMemoryDb {
    private List<String> users = new ArrayList<String>();

    public void seed() {
        for (int i = 0; i < 25; i++) {
            users.add("User" + i);
        }
    }

    public List<String> getUsers() {
        return Collections.unmodifiableList(users);
        //return List.copyOf(users);
    }
}