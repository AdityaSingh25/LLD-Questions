package com.example.rabc.demo.RepositoryPattern;

import java.util.List;

public interface UserRepository {
    
    public List<String> findUser(int limit, int offset);
}
