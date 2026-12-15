package com.example.rabc.demo.PracticeRepoAndIterator;

import java.util.List;

public interface UserRepositoryInterface {
    public List<String> getUsers(int limit , int offset );
}
